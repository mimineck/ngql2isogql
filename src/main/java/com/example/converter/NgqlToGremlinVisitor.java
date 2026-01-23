package com.example.converter;

import com.example.ngql.NgqlBaseVisitor;
import com.example.ngql.NgqlParser;
import java.util.List;

public class NgqlToGremlinVisitor extends NgqlBaseVisitor<String> {

    private final GremlinAppender appender = new GremlinAppender();

    @Override
    public String visitNgql_statement(NgqlParser.Ngql_statementContext ctx) {
        visitChildren(ctx);
        return appender.getGremlin();
    }

    // --- MATCH ---

    @Override
    public String visitMatch_statement(NgqlParser.Match_statementContext ctx) {
        // 1. Patterns
        // Support single path pattern for MVP
        if (ctx.path_pattern_list() != null && !ctx.path_pattern_list().path_pattern().isEmpty()) {
            visit(ctx.path_pattern_list().path_pattern(0));
        }

        // 2. Where
        if (ctx.where_clause() != null) {
            visit(ctx.where_clause());
        }

        // 3. Return
        if (ctx.return_clause() != null) {
            visit(ctx.return_clause());
        }
        return null;
    }

    @Override
    public String visitPath_pattern(NgqlParser.Path_patternContext ctx) {
        // Vertex
        visit(ctx.vertex_pattern(0));

        // Edges
        int edgeCount = ctx.edge_pattern().size();
        for (int i = 0; i < edgeCount; i++) {
            visit(ctx.edge_pattern(i));
            visit(ctx.vertex_pattern(i + 1));
        }
        return null;
    }

    @Override
    public String visitVertex_pattern(NgqlParser.Vertex_patternContext ctx) {
        // If it's the start (g), add .V()
        if (appender.getGremlin().equals("g")) {
            appender.V();
        }

        if (ctx.label_name() != null) {
            appender.hasLabel(ctx.label_name().getText());
        }

        if (ctx.variable_name() != null) {
            appender.as(ctx.variable_name().getText());
        }
        return null;
    }

    @Override
    public String visitEdge_pattern(NgqlParser.Edge_patternContext ctx) {
        String text = ctx.getText();
        boolean isOut = text.contains("->");

        String[] labels = null;
        if (ctx.label_list() != null) {
            labels = ctx.label_list().label_name().stream()
                    .map(node -> node.getText())
                    .toArray(String[]::new);
        }

        if (isOut) {
            appender.out(labels);
        } else {
            appender.in(labels);
        }

        // Edge variables logic would go here (requires outE/inV split)
        return null;
    }

    @Override
    public String visitWhere_clause(NgqlParser.Where_clauseContext ctx) {
        visitWhereExpression(ctx.expression());
        return null;
    }

    private void visitWhereExpression(NgqlParser.ExpressionContext expr) {
        if (expr instanceof NgqlParser.ExprLogicContext) {
            NgqlParser.ExprLogicContext logic = (NgqlParser.ExprLogicContext) expr;
            String op = logic.logical_operator().getText();
            if ("AND".equalsIgnoreCase(op)) {
                visitWhereExpression(logic.expression(0));
                visitWhereExpression(logic.expression(1));
            }
            // Simple MVP: Recursive AND only.
        } else if (expr instanceof NgqlParser.ExprParensContext) {
            visitWhereExpression(((NgqlParser.ExprParensContext)expr).expression());
        } else if (expr instanceof NgqlParser.ExprComparisonContext) {
            NgqlParser.ExprComparisonContext comp = (NgqlParser.ExprComparisonContext) expr;
            if (comp.expression(0) instanceof NgqlParser.ExprPropLookupContext) {
                NgqlParser.ExprPropLookupContext prop = (NgqlParser.ExprPropLookupContext) comp.expression(0);
                String var = prop.property_lookup().variable_name().getText();
                String key = prop.property_lookup().property_name().getText();
                String op = comp.comparison_operator().getText();

                Object val = null;
                if (comp.expression(1) instanceof NgqlParser.ExprConstantContext) {
                    val = parseConstant(((NgqlParser.ExprConstantContext) comp.expression(1)).constant());
                }

                if (val != null) {
                    appender.select(var).has(key, op, val);
                }
            }
        }
    }

    @Override
    public String visitReturn_clause(NgqlParser.Return_clauseContext ctx) {
        List<String> labels = new java.util.ArrayList<>();
        List<String> vars = new java.util.ArrayList<>();

        for (NgqlParser.Return_itemContext item : ctx.return_item_list().return_item()) {
            String var = null;
            if (item.expression() instanceof NgqlParser.ExprVarContext) {
                var = item.expression().getText();
            } else if (item.expression() instanceof NgqlParser.ExprPropLookupContext) {
                var = ((NgqlParser.ExprPropLookupContext)item.expression()).property_lookup().variable_name().getText();
            }

            if (var != null) {
                String label = item.variable_name() != null ? item.variable_name().getText() : var;
                labels.add(label);
                vars.add(var);
            }
        }

        if (labels.size() == 1) {
            appender.select(vars.get(0));
        } else if (labels.size() > 1) {
            appender.appendRaw(".project(");
            for(int i=0; i<labels.size(); i++) {
                if (i > 0) appender.appendRaw(", ");
                appender.appendRaw(GremlinAppender.quote(labels.get(i)));
            }
            appender.appendRaw(")");
            for(String var : vars) {
                appender.appendRaw(".by(select(" + GremlinAppender.quote(var) + "))");
            }
        }

        return null;
    }

    // --- INSERT VERTEX ---

    @Override
    public String visitInsert_vertex_statement(NgqlParser.Insert_vertex_statementContext ctx) {
        String label = ctx.label_name().getText();
        List<String> props = ctx.property_name_list().property_name().stream()
                .map(p -> p.getText())
                .toList();

        for (NgqlParser.Value_entryContext valCtx : ctx.value_list().value_entry()) {
            appender.addV(label);

            // ID
            String id = cleanQuote(valCtx.vertex_id().getText());
            appender.propertyId(id);

            List<NgqlParser.ConstantContext> values = valCtx.constant_list().constant();
            for (int i = 0; i < props.size() && i < values.size(); i++) {
                appender.property(props.get(i), parseConstant(values.get(i)));
            }
        }
        return null;
    }

    // --- INSERT EDGE ---

    @Override
    public String visitInsert_edge_statement(NgqlParser.Insert_edge_statementContext ctx) {
        String label = ctx.label_name().getText();
        List<String> props = ctx.property_name_list().property_name().stream()
                .map(p -> p.getText())
                .toList();

        // INSERT EDGE follows(p1) VALUES "101"->"102":(val)
        // Gremlin: g.V("101").addE("follows").to(g.V("102")).property("p1", val)

        for (NgqlParser.Edge_value_entryContext valCtx : ctx.edge_value_list().edge_value_entry()) {
            String srcId = cleanQuote(valCtx.vertex_id(0).getText());
            String dstId = cleanQuote(valCtx.vertex_id(1).getText());

            // We need a way to look up V by id. appender.V().hasId(...) or just V(id) if supported.
            // Standard Gremlin: g.V(id)

            // Reset buffer if needed? No, usually INSERT is the whole statement.
            // But we already have 'g' in appender.

            if (!appender.getGremlin().equals("g")) {
                // If we are chaining inserts, this gets messy.
                // g.V(1).addE...; g.V(2)...
                // We'll append ; ? No, single traversal.
                // We will assume single insert for MVP or broken logic.
            }

            // Hack to replace "g" with "g.V(src)"
            // appender is append-only.
            // Let's just append .V(src).addE(label).to(V(dst))...

            appender.appendRaw(".V(" + GremlinAppender.quote(srcId) + ")");
            appender.addE(label);
            appender.to("V(" + GremlinAppender.quote(dstId) + ")");

            List<NgqlParser.ConstantContext> values = valCtx.constant_list().constant();
            for (int i = 0; i < props.size() && i < values.size(); i++) {
                appender.property(props.get(i), parseConstant(values.get(i)));
            }
        }

        return null;
    }

    // --- Helpers ---

    private Object parseConstant(NgqlParser.ConstantContext ctx) {
        if (ctx.INTEGER() != null) return Integer.parseInt(ctx.INTEGER().getText());
        if (ctx.FLOAT() != null) return Double.parseDouble(ctx.FLOAT().getText());
        if (ctx.BOOLEAN() != null) return Boolean.parseBoolean(ctx.BOOLEAN().getText());
        if (ctx.STRING() != null) return cleanQuote(ctx.STRING().getText());
        return ctx.getText();
    }

    private String cleanQuote(String txt) {
        if ((txt.startsWith("\"") && txt.endsWith("\"")) || (txt.startsWith("'") && txt.endsWith("'"))) {
            return txt.substring(1, txt.length() - 1);
        }
        return txt;
    }
}
