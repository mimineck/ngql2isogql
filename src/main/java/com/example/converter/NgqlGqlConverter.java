package com.example.converter;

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
        String patterns = ctx.pattern().stream()
                .map(this::visit)
                .collect(Collectors.joining(", "));
        return "MATCH " + patterns;
    }

    @Override
    public String visitPattern(NgqlParser.PatternContext ctx) {
        return visit(ctx.pathPattern());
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
        if (ctx.varRef != null) {
            sb.append(ctx.varRef.getText());
        }
        if (ctx.lblRef != null) {
            sb.append(":").append(ctx.lblRef.getText());
        }
        sb.append(")");
        return sb.toString();
    }

    @Override
    public String visitEdgePattern(NgqlParser.EdgePatternContext ctx) {
        String start = ctx.getChild(0).getText(); // - or <-
        String end = ctx.getChild(ctx.getChildCount() - 1).getText(); // -> or -

        StringBuilder sb = new StringBuilder();
        sb.append(start).append("[");
        if (ctx.varRef != null) {
            sb.append(ctx.varRef.getText());
        }
        if (ctx.lblRef != null) {
            sb.append(":").append(ctx.lblRef.getText());
        }
        sb.append("]").append(end);
        return sb.toString();
    }

    @Override
    public String visitWhereClause(NgqlParser.WhereClauseContext ctx) {
        return "WHERE " + visit(ctx.expression());
    }

    @Override
    public String visitReturnClause(NgqlParser.ReturnClauseContext ctx) {
        String exprs = ctx.expression().stream()
                .map(this::visit)
                .collect(Collectors.joining(", "));
        return "RETURN " + exprs;
    }

    // Expressions

    @Override
    public String visitParenthesizedExpr(NgqlParser.ParenthesizedExprContext ctx) {
        return "(" + visit(ctx.expression()) + ")";
    }

    @Override
    public String visitMultiplicativeExpr(NgqlParser.MultiplicativeExprContext ctx) {
        return visit(ctx.expression(0)) + " " + ctx.op.getText() + " " + visit(ctx.expression(1));
    }

    @Override
    public String visitAdditiveExpr(NgqlParser.AdditiveExprContext ctx) {
        return visit(ctx.expression(0)) + " " + ctx.op.getText() + " " + visit(ctx.expression(1));
    }

    @Override
    public String visitRelationalExpr(NgqlParser.RelationalExprContext ctx) {
        String left = visit(ctx.expression(0));
        String right = visit(ctx.expression(1));
        String op = ctx.op.getText();
        if ("==".equals(op)) {
            op = "=";
        }
        return left + " " + op + " " + right;
    }

    @Override
    public String visitAndExpr(NgqlParser.AndExprContext ctx) {
        return visit(ctx.expression(0)) + " AND " + visit(ctx.expression(1));
    }

    @Override
    public String visitOrExpr(NgqlParser.OrExprContext ctx) {
        return visit(ctx.expression(0)) + " OR " + visit(ctx.expression(1));
    }

    @Override
    public String visitAtomExpr(NgqlParser.AtomExprContext ctx) {
        return visit(ctx.atom());
    }

    @Override
    public String visitAtom(NgqlParser.AtomContext ctx) {
        // Atom has 3 alternatives: propAccess, variable, literal
        // But in grammar `atom` is a parser rule with alternatives inside?
        // Wait, in grammar:
        // atom : propAccess | variable | literal ;
        // ANTLR generates visit methods for labeled alternatives if they are labeled.
        // Here they are NOT labeled. So `visitAtom` is called.
        // `ctx.propAccess()`, `ctx.variable()`, `ctx.literal()`

        if (ctx.propAccess() != null) {
            return visit(ctx.propAccess());
        } else if (ctx.variable() != null) {
            return visit(ctx.variable());
        } else if (ctx.literal() != null) {
            return visit(ctx.literal());
        }
        return "";
    }

    @Override
    public String visitPropAccess(NgqlParser.PropAccessContext ctx) {
        // identifier . identifier
        return ctx.identifier(0).getText() + "." + ctx.identifier(1).getText();
    }

    @Override
    public String visitVariable(NgqlParser.VariableContext ctx) {
        return ctx.identifier().getText();
    }

    @Override
    public String visitLiteral(NgqlParser.LiteralContext ctx) {
        return ctx.getText();
    }
}
