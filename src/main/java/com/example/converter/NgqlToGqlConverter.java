package com.example.converter;

import com.example.ngql.NgqlBaseVisitor;
import com.example.ngql.NgqlParser;
import org.antlr.v4.runtime.tree.TerminalNode;

import java.util.stream.Collectors;

public class NgqlToGqlConverter extends NgqlBaseVisitor<String> {

    @Override
    public String visitParse(NgqlParser.ParseContext ctx) {
        return visit(ctx.statement());
    }

    @Override
    public String visitStatement(NgqlParser.StatementContext ctx) {
        return visit(ctx.matchStatement());
    }

    @Override
    public String visitMatchStatement(NgqlParser.MatchStatementContext ctx) {
        StringBuilder gql = new StringBuilder();
        gql.append("MATCH ");
        gql.append(visit(ctx.pattern()));

        if (ctx.whereClause() != null) {
            gql.append(" ").append(visit(ctx.whereClause()));
        }

        gql.append(" ").append(visit(ctx.returnClause()));
        return gql.toString();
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
        for (int i = 0; i < ctx.edgePattern().size(); i++) {
            sb.append(visit(ctx.edgePattern(i)));
            sb.append(visit(ctx.nodePattern(i + 1)));
        }
        return sb.toString();
    }

    @Override
    public String visitNodePattern(NgqlParser.NodePatternContext ctx) {
        StringBuilder sb = new StringBuilder();
        sb.append("(");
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
    public String visitEdgePattern(NgqlParser.EdgePatternContext ctx) {
        StringBuilder sb = new StringBuilder();
        sb.append("-[");
        if (ctx.variable != null) {
            sb.append(ctx.variable.getText());
        }
        if (ctx.label != null) {
            sb.append(":").append(ctx.label.getText());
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
        if (ctx.K_AS() != null) {
            return expr + " AS " + ctx.IDENTIFIER().getText();
        }
        return expr;
    }

    @Override
    public String visitExpression(NgqlParser.ExpressionContext ctx) {
        if (ctx.operator() != null) {
            return visit(ctx.expression(0)) + " " + ctx.operator().getText() + " " + visit(ctx.expression(1));
        }
        if (ctx.getChildCount() == 3 && ctx.getChild(0).getText().equals("(")) {
            return "(" + visit(ctx.expression(0)) + ")";
        }
        return ctx.getText();
    }
}
