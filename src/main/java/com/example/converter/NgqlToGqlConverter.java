package com.example.converter;

import com.example.ngql.NgqlBaseVisitor;
import com.example.ngql.NgqlParser;
import org.antlr.v4.runtime.tree.TerminalNode;

import java.util.stream.Collectors;

public class NgqlToGqlConverter extends NgqlBaseVisitor<String> {

    private String currentDstAlias = "dst";

    @Override
    public String visitRoot(NgqlParser.RootContext ctx) {
        return visit(ctx.statement());
    }

    @Override
    public String visitGoStatement(NgqlParser.GoStatementContext ctx) {
        // GO FROM "v1", "v2" OVER edge WHERE ... YIELD ...
        // Target: MATCH (src)-[:edge]->(dst) WHERE id(src) IN ["v1", "v2"] AND ... RETURN ...

        String srcAlias = "src";
        currentDstAlias = "dst"; // Default destination alias

        StringBuilder gql = new StringBuilder();
        gql.append("MATCH (").append(srcAlias).append(")");

        // Edge
        String edge = ctx.edgeType().getText();
        gql.append("-[:").append(edge).append("]->(").append(currentDstAlias).append(")");

        // WHERE clause
        StringBuilder where = new StringBuilder();

        // ID filter
        String ids = ctx.vertexIdList().vertexId().stream()
                .map(v -> v.getText())
                .collect(Collectors.joining(", "));
        where.append("id(").append(srcAlias).append(") IN [").append(ids).append("]");

        // Additional WHERE
        if (ctx.whereClause() != null) {
            where.append(" AND (").append(visit(ctx.whereClause())).append(")");
        }

        gql.append(" WHERE ").append(where);

        // YIELD -> RETURN
        if (ctx.yieldClause() != null) {
            gql.append(" RETURN ").append(visit(ctx.yieldClause()));
        } else {
            // Default return?
            gql.append(" RETURN ").append(currentDstAlias);
        }

        return gql.toString();
    }

    @Override
    public String visitMatchStatement(NgqlParser.MatchStatementContext ctx) {
        StringBuilder gql = new StringBuilder();
        gql.append("MATCH ");
        gql.append(visit(ctx.pattern()));

        if (ctx.whereClause() != null) {
            gql.append(" WHERE ").append(visit(ctx.whereClause()));
        }

        if (ctx.returnClause() != null) {
            gql.append(" RETURN ").append(visit(ctx.returnClause()));
        }

        return gql.toString();
    }

    @Override
    public String visitPattern(NgqlParser.PatternContext ctx) {
        return ctx.patternPart().stream()
                .map(this::visit)
                .collect(Collectors.joining(", "));
    }

    @Override
    public String visitPatternPart(NgqlParser.PatternPartContext ctx) {
        StringBuilder sb = new StringBuilder();
        sb.append(visit(ctx.vertexPattern(0)));
        for (int i = 0; i < ctx.edgePattern().size(); i++) {
            sb.append(visit(ctx.edgePattern(i)));
            sb.append(visit(ctx.vertexPattern(i + 1)));
        }
        return sb.toString();
    }

    @Override
    public String visitVertexPattern(NgqlParser.VertexPatternContext ctx) {
        String var = ctx.variable != null ? ctx.variable.getText() : "";
        String label = ctx.label != null ? ":" + ctx.label.getText() : "";
        return "(" + var + label + ")";
    }

    @Override
    public String visitEdgePattern(NgqlParser.EdgePatternContext ctx) {
        String var = ctx.variable != null ? ctx.variable.getText() : "";
        String label = ctx.label != null ? ":" + ctx.label.getText() : "";

        if (ctx.getText().startsWith("<")) {
            return "<-[" + var + label + "]-";
        } else {
            return "-[" + var + label + "]->";
        }
    }

    @Override
    public String visitWhereClause(NgqlParser.WhereClauseContext ctx) {
        return visit(ctx.expression());
    }

    @Override
    public String visitYieldClause(NgqlParser.YieldClauseContext ctx) {
        return ctx.yieldItem().stream()
                .map(this::visit)
                .collect(Collectors.joining(", "));
    }

    @Override
    public String visitReturnClause(NgqlParser.ReturnClauseContext ctx) {
        return ctx.yieldItem().stream()
                .map(this::visit)
                .collect(Collectors.joining(", "));
    }

    @Override
    public String visitYieldItem(NgqlParser.YieldItemContext ctx) {
        String expr = visit(ctx.expression());
        if (ctx.alias != null) {
            return expr + " AS " + ctx.alias.getText();
        }
        return expr;
    }

    // Expressions

    @Override
    public String visitPropAccessExpr(NgqlParser.PropAccessExprContext ctx) {
        return visit(ctx.propAccess());
    }

    @Override
    public String visitPropAccess(NgqlParser.PropAccessContext ctx) {
        // (IDENTIFIER | $$) . IDENTIFIER
        String atomText = ctx.expressionAtom().getText();
        if ("$$".equals(atomText)) {
            atomText = currentDstAlias;
        }
        return atomText + "." + ctx.IDENTIFIER().getText();
    }

    @Override
    public String visitStringExpr(NgqlParser.StringExprContext ctx) {
        return ctx.getText();
    }

    @Override
    public String visitIntExpr(NgqlParser.IntExprContext ctx) {
        return ctx.getText();
    }

    @Override
    public String visitIdentifierExpr(NgqlParser.IdentifierExprContext ctx) {
        return ctx.getText();
    }

    @Override
    public String visitDollarDollarExpr(NgqlParser.DollarDollarExprContext ctx) {
        return currentDstAlias;
    }

    @Override
    public String visitParenExpr(NgqlParser.ParenExprContext ctx) {
        return "(" + visit(ctx.expression()) + ")";
    }

    @Override
    public String visitComparisonExpr(NgqlParser.ComparisonExprContext ctx) {
        String left = visit(ctx.expression(0));
        String right = visit(ctx.expression(1));
        // Operator logic.
        // We can get the operator text from the children list or check which token is present.
        // The operator is the second child (index 1) in the rule: expression (EQ | ...) expression
        String op = ctx.getChild(1).getText();
        if ("==".equals(op)) op = "=";
        return left + " " + op + " " + right;
    }

    @Override
    public String visitLogicExpr(NgqlParser.LogicExprContext ctx) {
        String left = visit(ctx.expression(0));
        String right = visit(ctx.expression(1));
        String op = ctx.getChild(1).getText().toUpperCase();
        if ("&&".equals(op)) op = "AND";
        if ("||".equals(op)) op = "OR";
        return left + " " + op + " " + right;
    }
}
