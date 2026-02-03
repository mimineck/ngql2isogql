package com.example.ngql;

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
        StringBuilder sb = new StringBuilder("(");
        if (ctx.variable() != null) {
            sb.append(ctx.variable().getText());
        }
        if (ctx.label() != null) {
            sb.append(":").append(ctx.label().getText());
        }
        sb.append(")");
        return sb.toString();
    }

    @Override
    public String visitEdgePattern(NgqlParser.EdgePatternContext ctx) {
         StringBuilder sb = new StringBuilder("-");
         // Check if the optional part exists (checking for '[' token or child count)
         // Grammar: '-' ( '[' (variable)? (':' label)? ']' )? '->';
         // If child count > 2 ('-' and '->'), then we have the middle part or part of it.

         // A safer way is checking if '[' is present in text or children
         boolean hasBracket = ctx.getText().contains("[");

         if (hasBracket) {
             sb.append("[");
             if (ctx.variable() != null) {
                 sb.append(ctx.variable().getText());
             }
             if (ctx.label() != null) {
                 sb.append(":").append(ctx.label().getText());
             }
             sb.append("]");
         }
         sb.append("->");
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

    @Override
    public String visitAtomExpr(NgqlParser.AtomExprContext ctx) {
        return visit(ctx.atom());
    }

    @Override
    public String visitPropAccessExpr(NgqlParser.PropAccessExprContext ctx) {
        return visit(ctx.propAccess());
    }

    @Override
    public String visitRelationalExpr(NgqlParser.RelationalExprContext ctx) {
        String left = visit(ctx.expression(0));
        String right = visit(ctx.expression(1));
        String op = ctx.op.getText();
        if ("==".equals(op)) {
            op = "="; // Convert nGQL == to ISO-GQL =
        }
        return left + " " + op + " " + right;
    }

    @Override
    public String visitLogicalAndExpr(NgqlParser.LogicalAndExprContext ctx) {
        return visit(ctx.expression(0)) + " AND " + visit(ctx.expression(1));
    }

    @Override
    public String visitLogicalOrExpr(NgqlParser.LogicalOrExprContext ctx) {
        return visit(ctx.expression(0)) + " OR " + visit(ctx.expression(1));
    }

    @Override
    public String visitPropAccess(NgqlParser.PropAccessContext ctx) {
        return ctx.variable().getText() + "." + ctx.Identifier().getText();
    }

    @Override
    public String visitAtom(NgqlParser.AtomContext ctx) {
        return ctx.getText();
    }
}
