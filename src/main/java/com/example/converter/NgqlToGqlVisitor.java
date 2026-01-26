package com.example.converter;

import com.example.ngql.NgqlBaseVisitor;
import com.example.ngql.NgqlParser;
import org.antlr.v4.runtime.tree.TerminalNode;

import java.util.stream.Collectors;
import java.util.List;

public class NgqlToGqlVisitor extends NgqlBaseVisitor<String> {

    @Override
    public String visitQuery(NgqlParser.QueryContext ctx) {
        return visit(ctx.statement());
    }

    @Override
    public String visitMatch_statement(NgqlParser.Match_statementContext ctx) {
        StringBuilder sb = new StringBuilder();
        sb.append("MATCH ");
        sb.append(visit(ctx.pattern()));
        if (ctx.where_clause() != null) {
            sb.append(" ").append(visit(ctx.where_clause()));
        }
        sb.append(" ").append(visit(ctx.return_clause()));
        return sb.toString();
    }

    @Override
    public String visitGo_statement(NgqlParser.Go_statementContext ctx) {
        StringBuilder sb = new StringBuilder();
        sb.append("MATCH ");

        String srcVar = "src";
        String dstVar = "dst";

        boolean reversely = ctx.over_clause().K_REVERSELY() != null;
        List<String> edgeTypes = ctx.over_clause().edge_type_list().ID().stream()
                .map(TerminalNode::getText)
                .collect(Collectors.toList());
        String edges = String.join("|", edgeTypes);

        String alias = "";
        if (edgeTypes.size() == 1) {
            alias = edgeTypes.get(0);
        }

        sb.append("(").append(srcVar).append(")");
        if (reversely) {
             sb.append("<-[").append(alias).append(":").append(edges).append("]-");
        } else {
             sb.append("-[").append(alias).append(":").append(edges).append("]->");
        }
        sb.append("(").append(dstVar).append(")");

        sb.append(" WHERE ");

        // Use field access for variable
        if (ctx.from_clause().variable != null) {
            sb.append(srcVar).append(".id = ").append(ctx.from_clause().variable.getText());
        } else {
            String ids = ctx.from_clause().vertex_id_list().STRING().stream()
                    .map(TerminalNode::getText)
                    .collect(Collectors.joining(", "));
            sb.append(srcVar).append(".id IN (").append(ids).append(")");
        }

        if (ctx.where_clause() != null) {
            String originalWhere = visit(ctx.where_clause());
            sb.append(" AND (").append(originalWhere.substring(6)).append(")");
        }

        if (ctx.yield_clause() != null) {
             sb.append(" RETURN ");
             String yieldContent = ctx.yield_clause().result_column().stream()
                 .map(this::visit)
                 .collect(Collectors.joining(", "));
             sb.append(yieldContent);
        }

        return sb.toString();
    }

    @Override
    public String visitPattern(NgqlParser.PatternContext ctx) {
        return ctx.path_pattern().stream()
                .map(this::visit)
                .collect(Collectors.joining(", "));
    }

    @Override
    public String visitPath_pattern(NgqlParser.Path_patternContext ctx) {
        StringBuilder sb = new StringBuilder();
        sb.append(visit(ctx.vertex_pattern(0)));
        for (int i = 0; i < ctx.edge_pattern().size(); i++) {
            sb.append(visit(ctx.edge_pattern(i)));
            sb.append(visit(ctx.vertex_pattern(i + 1)));
        }
        return sb.toString();
    }

    @Override
    public String visitVertex_pattern(NgqlParser.Vertex_patternContext ctx) {
        StringBuilder sb = new StringBuilder("(");
        if (ctx.variable != null) {
            sb.append(ctx.variable.getText());
        }
        if (ctx.label != null) {
            sb.append(" IS ").append(ctx.label.getText());
        }
        sb.append(")");
        return sb.toString();
    }

    @Override
    public String visitForwardEdge(NgqlParser.ForwardEdgeContext ctx) {
        return buildEdge(ctx.variable != null ? ctx.variable.getText() : null,
                         ctx.label != null ? ctx.label.getText() : null,
                         false, true);
    }

    @Override
    public String visitBackwardEdge(NgqlParser.BackwardEdgeContext ctx) {
        return buildEdge(ctx.variable != null ? ctx.variable.getText() : null,
                         ctx.label != null ? ctx.label.getText() : null,
                         true, false);
    }

    @Override
    public String visitUndirectedEdge(NgqlParser.UndirectedEdgeContext ctx) {
        return buildEdge(ctx.variable != null ? ctx.variable.getText() : null,
                         ctx.label != null ? ctx.label.getText() : null,
                         false, false);
    }

    private String buildEdge(String variable, String label, boolean backward, boolean forward) {
        StringBuilder sb = new StringBuilder();
        if (backward) sb.append("<");
        sb.append("-[");
        if (variable != null) sb.append(variable);
        if (label != null) sb.append(" IS ").append(label);
        sb.append("]-");
        if (forward) sb.append(">");
        return sb.toString();
    }

    @Override
    public String visitWhere_clause(NgqlParser.Where_clauseContext ctx) {
        return "WHERE " + visit(ctx.expression());
    }

    @Override
    public String visitReturn_clause(NgqlParser.Return_clauseContext ctx) {
        return "RETURN " + ctx.result_column().stream()
                .map(this::visit)
                .collect(Collectors.joining(", "));
    }

    @Override
    public String visitResult_column(NgqlParser.Result_columnContext ctx) {
        String expr = visit(ctx.expression());
        if (ctx.alias != null) {
            return expr + " AS " + ctx.alias.getText();
        }
        return expr;
    }

    @Override
    public String visitAtomExpr(NgqlParser.AtomExprContext ctx) {
        return visit(ctx.atom());
    }

    @Override
    public String visitParenExpr(NgqlParser.ParenExprContext ctx) {
        return "(" + visit(ctx.expression()) + ")";
    }

    @Override
    public String visitMultiplicativeExpr(NgqlParser.MultiplicativeExprContext ctx) {
        return visit(ctx.expression(0)) + " " + ctx.op.getText() + " " + visit(ctx.expression(1));
    }

    @Override
    public String visitAdditiveExpr(NgqlParser.AdditiveExprContext ctx) {
        return visit(ctx.expression(0)) + " " + ctx.op.getText() + " " + visit(ctx.expression(1));
    }

    @Override
    public String visitRelationalExpr(NgqlParser.RelationalExprContext ctx) {
        return visit(ctx.expression(0)) + " " + ctx.op.getText() + " " + visit(ctx.expression(1));
    }

    @Override
    public String visitAndExpr(NgqlParser.AndExprContext ctx) {
        return visit(ctx.expression(0)) + " AND " + visit(ctx.expression(1));
    }

    @Override
    public String visitOrExpr(NgqlParser.OrExprContext ctx) {
        return visit(ctx.expression(0)) + " OR " + visit(ctx.expression(1));
    }

    @Override
    public String visitIdentifierAtom(NgqlParser.IdentifierAtomContext ctx) {
        return ctx.getText();
    }

    @Override
    public String visitPropertyAccessAtom(NgqlParser.PropertyAccessAtomContext ctx) {
        return ctx.getText();
    }

    @Override
    public String visitStringAtom(NgqlParser.StringAtomContext ctx) {
        return ctx.getText();
    }

    @Override
    public String visitIntegerAtom(NgqlParser.IntegerAtomContext ctx) {
        return ctx.getText();
    }

    @Override
    public String visitBooleanAtom(NgqlParser.BooleanAtomContext ctx) {
        return ctx.getText();
    }
}
