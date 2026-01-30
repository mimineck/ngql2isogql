package com.example;

import com.example.ngql.NgqlBaseVisitor;
import com.example.ngql.NgqlParser;

public class NgqlGqlConverter extends NgqlBaseVisitor<String> {

    @Override
    public String visitNgql(NgqlParser.NgqlContext ctx) {
        return visit(ctx.statement());
    }

    @Override
    public String visitStatement(NgqlParser.StatementContext ctx) {
        StringBuilder sb = new StringBuilder();
        if (ctx.matchClause() != null) {
            sb.append(visit(ctx.matchClause()));
        }
        if (ctx.whereClause() != null) {
            if (sb.length() > 0) sb.append(" ");
            sb.append(visit(ctx.whereClause()));
        }
        if (ctx.returnClause() != null) {
            if (sb.length() > 0) sb.append(" ");
            sb.append(visit(ctx.returnClause()));
        }
        return sb.toString();
    }

    @Override
    public String visitMatchClause(NgqlParser.MatchClauseContext ctx) {
        return "MATCH " + visit(ctx.pattern());
    }

    @Override
    public String visitPattern(NgqlParser.PatternContext ctx) {
        StringBuilder sb = new StringBuilder();
        sb.append(visit(ctx.nodePattern(0)));
        for (int i = 1; i < ctx.nodePattern().size(); i++) {
             sb.append(visit(ctx.relationshipPattern(i - 1)));
             sb.append(visit(ctx.nodePattern(i)));
        }
        return sb.toString();
    }

    @Override
    public String visitNodePattern(NgqlParser.NodePatternContext ctx) {
        StringBuilder sb = new StringBuilder("(");
        if (ctx.variable != null) {
            sb.append(ctx.variable.getText());
        }
        if (ctx.label != null) {
            sb.append(":").append(ctx.label.getText());
        }
        sb.append(")");
        return sb.toString();
    }

    @Override
    public String visitRelationshipPattern(NgqlParser.RelationshipPatternContext ctx) {
        StringBuilder sb = new StringBuilder("-[");
        if (ctx.variable != null) {
            sb.append(ctx.variable.getText());
        }
        if (ctx.type != null) {
            sb.append(":").append(ctx.type.getText());
        }
        sb.append("]->");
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
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < ctx.expression().size(); i++) {
            if (i > 0) sb.append(", ");
            sb.append(visit(ctx.expression(i)));
        }
        return sb.toString();
    }

    @Override
    public String visitMultiplicative(NgqlParser.MultiplicativeContext ctx) {
        return visit(ctx.expression(0)) + " " + ctx.op.getText() + " " + visit(ctx.expression(1));
    }

    @Override
    public String visitAdditive(NgqlParser.AdditiveContext ctx) {
        return visit(ctx.expression(0)) + " " + ctx.op.getText() + " " + visit(ctx.expression(1));
    }

    @Override
    public String visitRelational(NgqlParser.RelationalContext ctx) {
        String op = ctx.op.getText();
        if ("==".equals(op)) {
            op = "=";
        }
        return visit(ctx.expression(0)) + " " + op + " " + visit(ctx.expression(1));
    }

    @Override
    public String visitLogicalAnd(NgqlParser.LogicalAndContext ctx) {
         return visit(ctx.expression(0)) + " AND " + visit(ctx.expression(1));
    }

    @Override
    public String visitLogicalOr(NgqlParser.LogicalOrContext ctx) {
         return visit(ctx.expression(0)) + " OR " + visit(ctx.expression(1));
    }

    @Override
    public String visitAtomExpr(NgqlParser.AtomExprContext ctx) {
        return visit(ctx.atom());
    }

    @Override
    public String visitPropAccess(NgqlParser.PropAccessContext ctx) {
        return ctx.identifier(0).getText() + "." + ctx.identifier(1).getText();
    }

    @Override
    public String visitVariable(NgqlParser.VariableContext ctx) {
        return ctx.getText();
    }

    @Override
    public String visitInteger(NgqlParser.IntegerContext ctx) {
        return ctx.getText();
    }

    @Override
    public String visitString(NgqlParser.StringContext ctx) {
        return ctx.getText();
    }

    @Override
    public String visitParenthesized(NgqlParser.ParenthesizedContext ctx) {
        return "(" + visit(ctx.expression()) + ")";
    }
}
