package com.example.ngql;

import java.util.stream.Collectors;
import org.antlr.v4.runtime.Token;

public class NgqlGqlConverter extends NgqlBaseVisitor<String> {

    @Override
    public String visitNgql(NgqlParser.NgqlContext ctx) {
        return visit(ctx.statement());
    }

    @Override
    public String visitMatchStatement(NgqlParser.MatchStatementContext ctx) {
        StringBuilder sb = new StringBuilder();
        sb.append("MATCH ");
        sb.append(visit(ctx.matchPattern()));

        if (ctx.expression() != null) {
            sb.append(" WHERE ");
            sb.append(visit(ctx.expression()));
        }

        sb.append(" RETURN ");
        sb.append(visit(ctx.returnList()));

        return sb.toString();
    }

    @Override
    public String visitMatchPattern(NgqlParser.MatchPatternContext ctx) {
        StringBuilder sb = new StringBuilder();
        sb.append(visit(ctx.nodePattern(0)));
        for (int i = 0; i < ctx.relationshipPattern().size(); i++) {
            sb.append(visit(ctx.relationshipPattern(i)));
            sb.append(visit(ctx.nodePattern(i + 1)));
        }
        return sb.toString();
    }

    @Override
    public String visitNodePattern(NgqlParser.NodePatternContext ctx) {
        StringBuilder sb = new StringBuilder();
        sb.append("(");
        if (ctx.varRef != null) {
            sb.append(ctx.varRef.getText());
        }
        if (ctx.lblRef != null) {
            sb.append(":");
            sb.append(ctx.lblRef.getText());
        }
        sb.append(")");
        return sb.toString();
    }

    @Override
    public String visitDirectedEdge(NgqlParser.DirectedEdgeContext ctx) {
        return buildEdge(ctx.varRef, ctx.lblRef, "-[", "]->");
    }

    @Override
    public String visitUndirectedEdge(NgqlParser.UndirectedEdgeContext ctx) {
        return buildEdge(ctx.varRef, ctx.lblRef, "-[", "]-");
    }

    @Override
    public String visitReverseEdge(NgqlParser.ReverseEdgeContext ctx) {
        return buildEdge(ctx.varRef, ctx.lblRef, "<-[", "]-");
    }

    private String buildEdge(Token varRef, Token lblRef, String left, String right) {
        StringBuilder sb = new StringBuilder();
        sb.append(left);
        if (varRef != null) sb.append(varRef.getText());
        if (lblRef != null) {
            sb.append(":");
            sb.append(lblRef.getText());
        }
        sb.append(right);
        return sb.toString();
    }

    @Override
    public String visitComparisonExpr(NgqlParser.ComparisonExprContext ctx) {
        String left = visit(ctx.expression(0));
        String right = visit(ctx.expression(1));
        String op = ctx.op.getText();

        // Transform nGQL '==' to ISO-GQL '='
        if ("==".equals(op)) {
            op = "=";
        }

        return left + " " + op + " " + right;
    }

    @Override
    public String visitLogicalExpr(NgqlParser.LogicalExprContext ctx) {
        String left = visit(ctx.expression(0));
        String right = visit(ctx.expression(1));
        return left + " " + ctx.op.getText() + " " + right;
    }

    @Override
    public String visitPropAccessExpr(NgqlParser.PropAccessExprContext ctx) {
        return visit(ctx.propAccess());
    }

    @Override
    public String visitPropAccess(NgqlParser.PropAccessContext ctx) {
        return ctx.varRef.getText() + "." + ctx.prop.getText();
    }

    @Override
    public String visitLiteralExpr(NgqlParser.LiteralExprContext ctx) {
        return ctx.getText();
    }

    @Override
    public String visitVariableExpr(NgqlParser.VariableExprContext ctx) {
        return ctx.varRef.getText();
    }

    @Override
    public String visitParenExpr(NgqlParser.ParenExprContext ctx) {
        return "(" + visit(ctx.expression()) + ")";
    }

    @Override
    public String visitReturnList(NgqlParser.ReturnListContext ctx) {
        return ctx.expression().stream()
                .map(this::visit)
                .collect(Collectors.joining(", "));
    }
}
