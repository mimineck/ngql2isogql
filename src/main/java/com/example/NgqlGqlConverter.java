package com.example;

import com.example.ngql.NgqlBaseVisitor;
import com.example.ngql.NgqlLexer;
import com.example.ngql.NgqlParser;
import org.antlr.v4.runtime.CharStreams;
import org.antlr.v4.runtime.CommonTokenStream;
import org.antlr.v4.runtime.tree.ParseTree;

public class NgqlGqlConverter {

    public String convert(String ngql) {
        NgqlLexer lexer = new NgqlLexer(CharStreams.fromString(ngql));
        CommonTokenStream tokens = new CommonTokenStream(lexer);
        NgqlParser parser = new NgqlParser(tokens);
        ParseTree tree = parser.query();

        NgqlToGqlVisitor visitor = new NgqlToGqlVisitor();
        return visitor.visit(tree);
    }

    private static class NgqlToGqlVisitor extends NgqlBaseVisitor<String> {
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
            return sb.toString().trim();
        }

        @Override
        public String visitMatchClause(NgqlParser.MatchClauseContext ctx) {
            StringBuilder sb = new StringBuilder("MATCH ");
            for (int i = 0; i < ctx.pattern().size(); i++) {
                if (i > 0) sb.append(", ");
                sb.append(visit(ctx.pattern(i)));
            }
            return sb.toString();
        }

        @Override
        public String visitPattern(NgqlParser.PatternContext ctx) {
             StringBuilder sb = new StringBuilder();
             sb.append(visit(ctx.nodePattern(0)));
             for (int i = 1; i < ctx.nodePattern().size(); i++) {
                 sb.append(visit(ctx.relationshipPattern(i-1)));
                 sb.append(visit(ctx.nodePattern(i)));
             }
             return sb.toString();
        }

        @Override
        public String visitNodePattern(NgqlParser.NodePatternContext ctx) {
            StringBuilder sb = new StringBuilder("(");
            if (ctx.variable != null) sb.append(ctx.variable.getText());
            if (ctx.label != null) sb.append(":").append(ctx.label.getText());
            if (ctx.properties() != null) {
                if (ctx.variable != null || ctx.label != null) {
                    sb.append(" ");
                }
                sb.append(visit(ctx.properties()));
            }
            sb.append(")");
            return sb.toString();
        }

        @Override
        public String visitRelationshipPattern(NgqlParser.RelationshipPatternContext ctx) {
             // Handle simple arrows
             if (ctx.variable == null && ctx.type == null && ctx.properties() == null) {
                 return ctx.getText();
             }

             // Complex relationship
             StringBuilder sb = new StringBuilder();
             if (ctx.getText().startsWith("<-")) sb.append("<-[");
             else sb.append("-[");

             if (ctx.variable != null) sb.append(ctx.variable.getText());
             if (ctx.type != null) sb.append(":").append(ctx.type.getText());
             if (ctx.properties() != null) sb.append(visit(ctx.properties()));

             sb.append("]");
             if (ctx.getText().endsWith("->")) sb.append("->");
             else sb.append("-");

             return sb.toString();
        }

        @Override
        public String visitProperties(NgqlParser.PropertiesContext ctx) {
            StringBuilder sb = new StringBuilder("{");
            for (int i = 0; i < ctx.property().size(); i++) {
                if (i > 0) sb.append(", ");
                sb.append(visit(ctx.property(i)));
            }
            sb.append("}");
            return sb.toString();
        }

        @Override
        public String visitProperty(NgqlParser.PropertyContext ctx) {
            return ctx.key.getText() + ": " + visit(ctx.value);
        }

        @Override
        public String visitWhereClause(NgqlParser.WhereClauseContext ctx) {
            return "WHERE " + visit(ctx.expression());
        }

        @Override
        public String visitReturnClause(NgqlParser.ReturnClauseContext ctx) {
            StringBuilder sb = new StringBuilder("RETURN ");
            for (int i = 0; i < ctx.returnItem().size(); i++) {
                if (i > 0) sb.append(", ");
                sb.append(visit(ctx.returnItem(i)));
            }
            return sb.toString();
        }

        @Override
        public String visitReturnItem(NgqlParser.ReturnItemContext ctx) {
            String expr = visit(ctx.expression());
            if (ctx.IDENTIFIER() != null) {
                return expr + " AS " + ctx.IDENTIFIER().getText();
            }
            return expr;
        }

        // Expressions
        @Override
        public String visitParenthesizedExpression(NgqlParser.ParenthesizedExpressionContext ctx) {
            return "(" + visit(ctx.expression()) + ")";
        }

        @Override
        public String visitMultiplicativeExpression(NgqlParser.MultiplicativeExpressionContext ctx) {
            return visit(ctx.expression(0)) + " " + ctx.op.getText() + " " + visit(ctx.expression(1));
        }

        @Override
        public String visitAdditiveExpression(NgqlParser.AdditiveExpressionContext ctx) {
            return visit(ctx.expression(0)) + " " + ctx.op.getText() + " " + visit(ctx.expression(1));
        }

        @Override
        public String visitComparisonExpression(NgqlParser.ComparisonExpressionContext ctx) {
            String op = ctx.op.getText();
            if ("==".equals(op)) {
                op = "="; // The Core Transformation
            }
            return visit(ctx.expression(0)) + " " + op + " " + visit(ctx.expression(1));
        }

        @Override
        public String visitAndExpression(NgqlParser.AndExpressionContext ctx) {
            return visit(ctx.expression(0)) + " AND " + visit(ctx.expression(1));
        }

        @Override
        public String visitOrExpression(NgqlParser.OrExpressionContext ctx) {
            return visit(ctx.expression(0)) + " OR " + visit(ctx.expression(1));
        }

        @Override
        public String visitAtomExpression(NgqlParser.AtomExpressionContext ctx) {
            return visit(ctx.atom());
        }

        @Override
        public String visitVariable(NgqlParser.VariableContext ctx) {
            return ctx.getText();
        }

        @Override
        public String visitPropertyAccess(NgqlParser.PropertyAccessContext ctx) {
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
        public String visitBooleanLiteral(NgqlParser.BooleanLiteralContext ctx) {
            return ctx.getText();
        }

        @Override
        protected String defaultResult() {
            return "";
        }
    }
}
