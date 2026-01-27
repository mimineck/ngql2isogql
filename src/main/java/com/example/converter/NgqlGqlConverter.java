package com.example.converter;

import com.example.ngql.NgqlBaseVisitor;
import com.example.ngql.NgqlParser;

import java.util.stream.Collectors;

public class NgqlGqlConverter extends NgqlBaseVisitor<String> {

    @Override
    public String visitRoot(NgqlParser.RootContext ctx) {
        return visit(ctx.statement());
    }

    @Override
    public String visitMatchStatement(NgqlParser.MatchStatementContext ctx) {
        StringBuilder sb = new StringBuilder();
        sb.append("MATCH ");
        sb.append(visit(ctx.matchPattern()));

        if (ctx.whereClause() != null) {
            sb.append(" ").append(visit(ctx.whereClause()));
        }

        sb.append(" ").append(visit(ctx.returnClause()));
        return sb.toString();
    }

    @Override
    public String visitMatchPattern(NgqlParser.MatchPatternContext ctx) {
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
        StringBuilder sb = new StringBuilder("(");
        if (ctx.variable() != null) {
            sb.append(visit(ctx.variable()));
        }
        if (ctx.label() != null) {
            sb.append(":").append(visit(ctx.label()));
        }
        if (ctx.whereClause() != null) {
            sb.append(" WHERE ").append(visit(ctx.whereClause().expression()));
        }
        sb.append(")");
        return sb.toString();
    }

    @Override
    public String visitEdgePattern(NgqlParser.EdgePatternContext ctx) {
        // Handle simple cases directly
        if (ctx.getChildCount() == 1 && ctx.ARROW() != null) {
            return ctx.ARROW().getText();
        }

        String text = ctx.getText();
        StringBuilder sb = new StringBuilder();

        boolean isLeft = text.contains("<-");
        boolean isRight = text.contains("->");

        if (isLeft) {
            sb.append("<-[");
        } else {
            sb.append("-[");
        }

        if (ctx.variable() != null) {
            sb.append(visit(ctx.variable()));
        }
        if (ctx.label() != null) {
            sb.append(":").append(visit(ctx.label()));
        }
        if (ctx.whereClause() != null) {
             sb.append(" WHERE ").append(visit(ctx.whereClause().expression()));
        }

        sb.append("]");

        if (isRight) {
            sb.append("->");
        } else {
            sb.append("-");
        }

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

    private String mapOperator(String op) {
        if ("==".equals(op)) {
            return "=";
        }
        return op;
    }

    @Override
    public String visitExpression(NgqlParser.ExpressionContext ctx) {
        if (ctx.getChildCount() == 3) {
            if (ctx.LPAREN() != null) {
                return "(" + visit(ctx.expression(0)) + ")";
            }
            if (ctx.DOT() != null) {
                return visit(ctx.variable()) + "." + visit(ctx.identifier());
            }
            // binary operator
            String op = ctx.operator().getText();
            return visit(ctx.expression(0)) + " " + mapOperator(op) + " " + visit(ctx.expression(1));
        }
        return ctx.getText();
    }

    @Override
    public String visitVariable(NgqlParser.VariableContext ctx) {
        return ctx.getText();
    }

    @Override
    public String visitLabel(NgqlParser.LabelContext ctx) {
        return ctx.getText();
    }

    @Override
    public String visitIdentifier(NgqlParser.IdentifierContext ctx) {
        return ctx.getText();
    }
}
