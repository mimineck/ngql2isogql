package com.example.ngql;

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
        if (ctx.returnClause() != null) {
            sb.append(" ").append(visit(ctx.returnClause()));
        }
        return sb.toString();
    }

    @Override
    public String visitMatchClause(NgqlParser.MatchClauseContext ctx) {
        return "MATCH " + visit(ctx.pattern());
    }

    @Override
    public String visitPattern(NgqlParser.PatternContext ctx) {
        return visit(ctx.nodePattern());
    }

    @Override
    public String visitNodePattern(NgqlParser.NodePatternContext ctx) {
        StringBuilder sb = new StringBuilder("(");
        if (ctx.varRef != null) {
            sb.append(visit(ctx.varRef));
        }
        if (ctx.lblRef != null) {
            sb.append(":").append(visit(ctx.lblRef));
        }
        sb.append(")");
        return sb.toString();
    }

    @Override
    public String visitWhereClause(NgqlParser.WhereClauseContext ctx) {
        return "WHERE " + visit(ctx.expression());
    }

    @Override
    public String visitReturnClause(NgqlParser.ReturnClauseContext ctx) {
        return "RETURN " + visit(ctx.expressionList());
    }

    @Override
    public String visitExpressionList(NgqlParser.ExpressionListContext ctx) {
        return ctx.expression().stream()
                .map(this::visit)
                .collect(Collectors.joining(", "));
    }

    // Expressions

    @Override
    public String visitMultiplicative(NgqlParser.MultiplicativeContext ctx) {
        return visit(ctx.left) + " " + ctx.bop.getText() + " " + visit(ctx.right);
    }

    @Override
    public String visitAdditive(NgqlParser.AdditiveContext ctx) {
        return visit(ctx.left) + " " + ctx.bop.getText() + " " + visit(ctx.right);
    }

    @Override
    public String visitRelational(NgqlParser.RelationalContext ctx) {
        String op = ctx.bop.getText();
        if ("==".equals(op)) {
            op = "=";
        }
        return visit(ctx.left) + " " + op + " " + visit(ctx.right);
    }

    @Override
    public String visitAnd(NgqlParser.AndContext ctx) {
        return visit(ctx.left) + " AND " + visit(ctx.right);
    }

    @Override
    public String visitOr(NgqlParser.OrContext ctx) {
        return visit(ctx.left) + " OR " + visit(ctx.right);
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
    public String visitVariable(NgqlParser.VariableContext ctx) {
        return visit(ctx.identifier());
    }

    @Override
    public String visitPropAccess(NgqlParser.PropAccessContext ctx) {
        return visit(ctx.identifier(0)) + "." + visit(ctx.identifier(1));
    }

    @Override
    public String visitIntegerLiteral(NgqlParser.IntegerLiteralContext ctx) {
        return visit(ctx.integer());
    }

    @Override
    public String visitStringLiteralExpr(NgqlParser.StringLiteralExprContext ctx) {
        return visit(ctx.stringLiteral());
    }

    // Primitives

    @Override
    public String visitIdentifier(NgqlParser.IdentifierContext ctx) {
        return ctx.getText();
    }

    @Override
    public String visitInteger(NgqlParser.IntegerContext ctx) {
        return ctx.getText();
    }

    @Override
    public String visitStringLiteral(NgqlParser.StringLiteralContext ctx) {
        return ctx.getText();
    }
}
