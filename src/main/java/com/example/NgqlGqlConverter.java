package com.example;

import com.example.ngql.NgqlBaseVisitor;
import com.example.ngql.NgqlParser;

import java.util.stream.Collectors;

public class NgqlGqlConverter extends NgqlBaseVisitor<String> {

    @Override
    public String visitRoot(NgqlParser.RootContext ctx) {
        return visit(ctx.query());
    }

    @Override
    public String visitQuery(NgqlParser.QueryContext ctx) {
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
        String patterns = ctx.pattern().stream()
                .map(this::visit)
                .collect(Collectors.joining(", "));
        return "MATCH " + patterns;
    }

    @Override
    public String visitPattern(NgqlParser.PatternContext ctx) {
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
        if (ctx.variable() != null) {
            sb.append(visit(ctx.variable()));
        }
        if (ctx.label() != null) {
            sb.append(":");
            sb.append(visit(ctx.label()));
        }
        sb.append(")");
        return sb.toString();
    }

    @Override
    public String visitRelRightWithBody(NgqlParser.RelRightWithBodyContext ctx) {
        return buildRel("-", "->", ctx.variable(), ctx.label());
    }

    @Override
    public String visitRelLeftWithBody(NgqlParser.RelLeftWithBodyContext ctx) {
        return buildRel("<-", "-", ctx.variable(), ctx.label());
    }

    @Override
    public String visitRelUndirWithBody(NgqlParser.RelUndirWithBodyContext ctx) {
        return buildRel("-", "-", ctx.variable(), ctx.label());
    }

    @Override
    public String visitRelUndir(NgqlParser.RelUndirContext ctx) {
        return "--";
    }

    @Override
    public String visitRelRight(NgqlParser.RelRightContext ctx) {
        return "-->";
    }

    @Override
    public String visitRelLeft(NgqlParser.RelLeftContext ctx) {
        return "<--";
    }

    private String buildRel(String left, String right, NgqlParser.VariableContext var, NgqlParser.LabelContext label) {
        StringBuilder sb = new StringBuilder(left);
        sb.append("[");
        if (var != null) {
            sb.append(visit(var));
        }
        if (label != null) {
            sb.append(":");
            sb.append(visit(label));
        }
        sb.append("]");
        sb.append(right);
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
    public String visitMulDivMod(NgqlParser.MulDivModContext ctx) {
        return visit(ctx.expression(0)) + " " + ctx.getChild(1).getText() + " " + visit(ctx.expression(1));
    }

    @Override
    public String visitAddSub(NgqlParser.AddSubContext ctx) {
        return visit(ctx.expression(0)) + " " + ctx.getChild(1).getText() + " " + visit(ctx.expression(1));
    }

    @Override
    public String visitComparison(NgqlParser.ComparisonContext ctx) {
        String op = ctx.getChild(1).getText();
        if ("==".equals(op)) {
            op = "=";
        }
        return visit(ctx.expression(0)) + " " + op + " " + visit(ctx.expression(1));
    }

    @Override
    public String visitLogic(NgqlParser.LogicContext ctx) {
        return visit(ctx.expression(0)) + " " + ctx.getChild(1).getText() + " " + visit(ctx.expression(1));
    }

    @Override
    public String visitAtomExpr(NgqlParser.AtomExprContext ctx) {
        return visit(ctx.atom());
    }

    @Override
    public String visitParenAtom(NgqlParser.ParenAtomContext ctx) {
        return "(" + visit(ctx.expression()) + ")";
    }

    @Override
    public String visitFuncAtom(NgqlParser.FuncAtomContext ctx) {
        return visit(ctx.functionCall());
    }

    @Override
    public String visitPropAtom(NgqlParser.PropAtomContext ctx) {
        return visit(ctx.propAccess());
    }

    @Override
    public String visitVarAtom(NgqlParser.VarAtomContext ctx) {
        return visit(ctx.variable());
    }

    @Override
    public String visitStringAtom(NgqlParser.StringAtomContext ctx) {
        return ctx.getText();
    }

    @Override
    public String visitIntAtom(NgqlParser.IntAtomContext ctx) {
        return ctx.getText();
    }

    @Override
    public String visitPropAccess(NgqlParser.PropAccessContext ctx) {
        return visit(ctx.variable()) + "." + ctx.Identifier().getText();
    }

    @Override
    public String visitFunctionCall(NgqlParser.FunctionCallContext ctx) {
        String args = "";
        if (ctx.expression() != null && !ctx.expression().isEmpty()) {
            args = ctx.expression().stream()
                    .map(this::visit)
                    .collect(Collectors.joining(", "));
        }
        return ctx.Identifier().getText() + "(" + args + ")";
    }

    @Override
    public String visitVariable(NgqlParser.VariableContext ctx) {
        return ctx.getText();
    }

    @Override
    public String visitLabel(NgqlParser.LabelContext ctx) {
        return ctx.getText();
    }
}
