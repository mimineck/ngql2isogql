package com.example.converter;

import com.example.ngql.NgqlBaseVisitor;
import com.example.ngql.NgqlParser;
import java.util.stream.Collectors;

public class NgqlGqlConverter extends NgqlBaseVisitor<String> {

    @Override
    public String visitNgql(NgqlParser.NgqlContext ctx) {
        return visit(ctx.statement());
    }

    @Override
    public String visitStatement(NgqlParser.StatementContext ctx) {
        StringBuilder sb = new StringBuilder();
        sb.append(visit(ctx.matchClause()));
        if (ctx.whereClause() != null) {
            sb.append(" ").append(visit(ctx.whereClause()));
        }
        sb.append(" ").append(visit(ctx.returnClause()));
        return sb.toString();
    }

    @Override
    public String visitMatchClause(NgqlParser.MatchClauseContext ctx) {
        return "MATCH " + visit(ctx.patternList());
    }

    @Override
    public String visitPatternList(NgqlParser.PatternListContext ctx) {
        return ctx.pattern().stream()
                .map(this::visit)
                .collect(Collectors.joining(", "));
    }

    @Override
    public String visitPattern(NgqlParser.PatternContext ctx) {
        StringBuilder sb = new StringBuilder();
        sb.append(visit(ctx.nodePattern(0)));
        for (int i = 0; i < ctx.edgePattern().size(); i++) {
            sb.append(visit(ctx.edgePattern(i)));
            sb.append(visit(ctx.nodePattern(i + 1)));
        }
        return sb.toString();
    }

    @Override
    public String visitNodePattern(NgqlParser.NodePatternContext ctx) {
        String var = ctx.variable != null ? ctx.variable.getText() : "";
        String label = ctx.label != null ? ctx.label.getText() : "";

        StringBuilder sb = new StringBuilder("(");
        sb.append(var);
        if (!label.isEmpty()) {
            sb.append(":").append(label);
        }
        sb.append(")");
        return sb.toString();
    }

    @Override
    public String visitDirectedEdge(NgqlParser.DirectedEdgeContext ctx) {
         return buildEdge(ctx.variable != null ? ctx.variable.getText() : "",
                          ctx.label != null ? ctx.label.getText() : "",
                          "-[", "]->");
    }

    @Override
    public String visitInverseEdge(NgqlParser.InverseEdgeContext ctx) {
         return buildEdge(ctx.variable != null ? ctx.variable.getText() : "",
                          ctx.label != null ? ctx.label.getText() : "",
                          "<-[", "]-");
    }

    @Override
    public String visitUndirectedEdge(NgqlParser.UndirectedEdgeContext ctx) {
         return buildEdge(ctx.variable != null ? ctx.variable.getText() : "",
                          ctx.label != null ? ctx.label.getText() : "",
                          "-[", "]-");
    }

    private String buildEdge(String var, String label, String start, String end) {
        StringBuilder sb = new StringBuilder(start);
        sb.append(var);
        if (!label.isEmpty()) {
            sb.append(":").append(label);
        }
        sb.append(end);
        return sb.toString();
    }

    @Override
    public String visitWhereClause(NgqlParser.WhereClauseContext ctx) {
        return "WHERE " + visit(ctx.expression());
    }

    @Override
    public String visitReturnClause(NgqlParser.ReturnClauseContext ctx) {
        return "RETURN " + visit(ctx.returnList());
    }

    @Override
    public String visitReturnList(NgqlParser.ReturnListContext ctx) {
        return ctx.returnItem().stream()
                .map(this::visit)
                .collect(Collectors.joining(", "));
    }

    @Override
    public String visitReturnItem(NgqlParser.ReturnItemContext ctx) {
        String expr = visit(ctx.expression());
        if (ctx.alias != null) {
            return expr + " AS " + ctx.alias.getText();
        }
        return expr;
    }

    @Override
    public String visitParenExpr(NgqlParser.ParenExprContext ctx) {
        return "(" + visit(ctx.expression()) + ")";
    }

    @Override
    public String visitComparisonExpr(NgqlParser.ComparisonExprContext ctx) {
        String left = visit(ctx.left);
        String right = visit(ctx.right);
        String op = ctx.op.getText();

        // Convert operators
        if ("==".equals(op)) {
            op = "=";
        }

        return left + " " + op + " " + right;
    }

    @Override
    public String visitLogicalAndExpr(NgqlParser.LogicalAndExprContext ctx) {
        return visit(ctx.left) + " AND " + visit(ctx.right);
    }

    @Override
    public String visitLogicalOrExpr(NgqlParser.LogicalOrExprContext ctx) {
        return visit(ctx.left) + " OR " + visit(ctx.right);
    }

    @Override
    public String visitPropAccessExpr(NgqlParser.PropAccessExprContext ctx) {
        return visit(ctx.propAccess());
    }

    @Override
    public String visitAtomExpr(NgqlParser.AtomExprContext ctx) {
        return visit(ctx.atom());
    }

    @Override
    public String visitPropAccess(NgqlParser.PropAccessContext ctx) {
        return ctx.variable.getText() + "." + ctx.property.getText();
    }

    @Override
    public String visitAtom(NgqlParser.AtomContext ctx) {
        if (ctx.variable != null) {
            return ctx.variable.getText();
        }
        return visit(ctx.literal());
    }

    @Override
    public String visitLiteral(NgqlParser.LiteralContext ctx) {
        return ctx.getText();
    }
}
