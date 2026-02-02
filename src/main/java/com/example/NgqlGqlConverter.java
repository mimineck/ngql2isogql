package com.example;

import com.example.ngql.NgqlBaseVisitor;
import com.example.ngql.NgqlParser;
import org.antlr.v4.runtime.tree.TerminalNode;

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
        return ctx.pathPattern().stream()
                .map(this::visit)
                .collect(Collectors.joining(", "));
    }

    @Override
    public String visitPathPattern(NgqlParser.PathPatternContext ctx) {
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
        StringBuilder sb = new StringBuilder("(");
        if (ctx.variable != null) {
            sb.append(ctx.variable.getText());
        }
        if (ctx.label != null) {
            sb.append(":").append(ctx.label.getText());
        }
        if (ctx.mapLiteral() != null) {
            sb.append(" ").append(visit(ctx.mapLiteral()));
        }
        sb.append(")");
        return sb.toString();
    }

    @Override
    public String visitRelationshipPattern(NgqlParser.RelationshipPatternContext ctx) {
        StringBuilder sb = new StringBuilder();
        boolean leftArrow = ctx.LT() != null;
        boolean rightArrow = ctx.GT() != null;

        if (leftArrow) sb.append("<-");
        else sb.append("-");

        sb.append("[");
        if (ctx.variable != null) {
            sb.append(ctx.variable.getText());
        }
        if (ctx.label != null) {
            sb.append(":").append(ctx.label.getText());
        }
        if (ctx.mapLiteral() != null) {
            sb.append(" ").append(visit(ctx.mapLiteral()));
        }
        sb.append("]");

        if (rightArrow) sb.append("->");
        else sb.append("-");

        return sb.toString();
    }

    @Override
    public String visitWhereClause(NgqlParser.WhereClauseContext ctx) {
        return "WHERE " + visit(ctx.expression());
    }

    @Override
    public String visitReturnClause(NgqlParser.ReturnClauseContext ctx) {
        return "RETURN " + ctx.expression().stream()
                .map(this::visit)
                .collect(Collectors.joining(", "));
    }

    @Override
    public String visitExpression(NgqlParser.ExpressionContext ctx) {
        return visit(ctx.logicalOrExpr());
    }

    @Override
    public String visitLogicalOrExpr(NgqlParser.LogicalOrExprContext ctx) {
        return ctx.logicalAndExpr().stream()
                .map(this::visit)
                .collect(Collectors.joining(" OR "));
    }

    @Override
    public String visitLogicalAndExpr(NgqlParser.LogicalAndExprContext ctx) {
        return ctx.relationalExpr().stream()
                .map(this::visit)
                .collect(Collectors.joining(" AND "));
    }

    @Override
    public String visitRelationalExpr(NgqlParser.RelationalExprContext ctx) {
        String result = visit(ctx.additiveExpr(0));
        int n = ctx.additiveExpr().size();
        for (int i = 1; i < n; i++) {
            String op = ctx.getChild(2 * i - 1).getText();
            // nGQL '==' -> GQL '=' usually.
            if (op.equals("==")) op = "=";

            result += " " + op + " " + visit(ctx.additiveExpr(i));
        }
        return result;
    }

    @Override
    public String visitAdditiveExpr(NgqlParser.AdditiveExprContext ctx) {
        String result = visit(ctx.multiplicativeExpr(0));
        int n = ctx.multiplicativeExpr().size();
        for (int i = 1; i < n; i++) {
            String op = ctx.getChild(2 * i - 1).getText();
            result += " " + op + " " + visit(ctx.multiplicativeExpr(i));
        }
        return result;
    }

    @Override
    public String visitMultiplicativeExpr(NgqlParser.MultiplicativeExprContext ctx) {
        String result = visit(ctx.atom(0));
        int n = ctx.atom().size();
        for (int i = 1; i < n; i++) {
            String op = ctx.getChild(2 * i - 1).getText();
            result += " " + op + " " + visit(ctx.atom(i));
        }
        return result;
    }

    @Override
    public String visitParenthesizedExpr(NgqlParser.ParenthesizedExprContext ctx) {
        return "(" + visit(ctx.expression()) + ")";
    }

    @Override
    public String visitVariable(NgqlParser.VariableContext ctx) {
        return ctx.getText();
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
    public String visitPropAccess(NgqlParser.PropAccessContext ctx) {
        return ctx.IDENTIFIER(0).getText() + "." + ctx.IDENTIFIER(1).getText();
    }

    @Override
    public String visitMapLiteral(NgqlParser.MapLiteralContext ctx) {
        if (ctx.mapEntry() == null || ctx.mapEntry().isEmpty()) {
            return "{}";
        }
        return "{" + ctx.mapEntry().stream()
                .map(this::visit)
                .collect(Collectors.joining(", ")) + "}";
    }

    @Override
    public String visitMapEntry(NgqlParser.MapEntryContext ctx) {
        return ctx.IDENTIFIER().getText() + ": " + visit(ctx.expression());
    }
}
