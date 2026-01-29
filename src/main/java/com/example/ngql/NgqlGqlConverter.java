package com.example.ngql;

import java.util.stream.Collectors;

public class NgqlGqlConverter extends NgqlBaseVisitor<String> {

    @Override
    public String visitQuery(NgqlParser.QueryContext ctx) {
        StringBuilder sb = new StringBuilder();
        if (ctx.matchClause() != null) {
            sb.append(visit(ctx.matchClause()));
        }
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
        String patterns = ctx.pattern().stream()
                .map(this::visit)
                .collect(Collectors.joining(", "));
        return "MATCH " + patterns;
    }

    @Override
    public String visitPattern(NgqlParser.PatternContext ctx) {
        return visit(ctx.nodePattern());
    }

    @Override
    public String visitNodePattern(NgqlParser.NodePatternContext ctx) {
        StringBuilder sb = new StringBuilder();
        sb.append("(");
        if (ctx.variable != null) {
            sb.append(visit(ctx.variable));
        }
        if (ctx.label != null) {
            sb.append(":").append(visit(ctx.label));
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
        String expressions = ctx.expression().stream()
                .map(this::visit)
                .collect(Collectors.joining(", "));
        return "RETURN " + expressions;
    }

    @Override
    public String visitVariable(NgqlParser.VariableContext ctx) {
        return visit(ctx.identifier());
    }

    @Override
    public String visitStringLiteral(NgqlParser.StringLiteralContext ctx) {
        return ctx.getText();
    }

    @Override
    public String visitIntegerLiteral(NgqlParser.IntegerLiteralContext ctx) {
        return ctx.getText();
    }

    @Override
    public String visitPropertyAccess(NgqlParser.PropertyAccessContext ctx) {
        return ctx.getText();
    }

    @Override
    public String visitComparisonExpression(NgqlParser.ComparisonExpressionContext ctx) {
        String left = visit(ctx.expression(0));
        String op = ctx.op.getText();
        String right = visit(ctx.expression(1));

        // Convert nGQL specific operators to GQL/SQL standard if necessary
        if ("==".equals(op)) {
            op = "=";
        }

        return left + " " + op + " " + right;
    }

    @Override
    public String visitParenExpression(NgqlParser.ParenExpressionContext ctx) {
        return "(" + visit(ctx.expression()) + ")";
    }

    @Override
    public String visitIdentifier(NgqlParser.IdentifierContext ctx) {
        return ctx.getText();
    }
}
