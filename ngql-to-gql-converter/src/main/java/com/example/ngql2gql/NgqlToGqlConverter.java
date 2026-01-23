package com.example.ngql2gql;

import com.example.ngql2gql.parser.*;
import org.antlr.v4.runtime.tree.TerminalNode;

import java.util.List;
import java.util.stream.Collectors;

public class NgqlToGqlConverter extends NgqlBaseVisitor<String> {

    @Override
    public String visitParse(NgqlParser.ParseContext ctx) {
        return visit(ctx.statement());
    }

    @Override
    public String visitGoStatement(NgqlParser.GoStatementContext ctx) {
        // GO FROM idList OVER edgeList (WHERE ...)? (YIELD ...)?

        // Handle IDs
        List<String> ids = ctx.idList().STRING().stream()
                .map(TerminalNode::getText)
                .collect(Collectors.toList());

        String whereIdClause;
        if (ids.size() == 1) {
            whereIdClause = "id(n) = " + ids.get(0);
        } else {
            whereIdClause = "id(n) IN [" + String.join(", ", ids) + "]";
        }

        // Handle Edges
        List<String> edges = ctx.edgeList().identifier().stream()
                .map(rule -> rule.getText())
                .collect(Collectors.toList());
        String edgeStr = String.join("|", edges);

        StringBuilder gql = new StringBuilder();
        gql.append("MATCH (n)-[e:").append(edgeStr).append("]->(m)");
        gql.append(" WHERE ").append(whereIdClause);

        if (ctx.whereClause() != null) {
            // Naive handling of WHERE clause
            // In a real converter, we would recursively visit the expression tree
            // and transform variables (e.g., properties of edge).
            gql.append(" AND ").append(ctx.whereClause().getText());
        }

        if (ctx.yieldClause() != null) {
            // Naive handling of YIELD clause
            // Replace common nGQL specific aliases if possible, or just pass through
            String yieldContent = ctx.yieldClause().expressionList().getText();
            gql.append(" RETURN ").append(yieldContent);
        } else {
            gql.append(" RETURN m");
        }

        return gql.toString();
    }

    @Override
    public String visitMatchStatement(NgqlParser.MatchStatementContext ctx) {
        // MATCH ...
        // We will reconstruct the string.
        // Note: calling getText() on rules often ignores whitespace,
        // so it might result in "MATCH(n)RETURNn".
        // Better to visit children or just reconstruction with spaces.

        StringBuilder gql = new StringBuilder("MATCH ");

        // We really should visit the pattern to format it correctly,
        // but for this demo, let's try to preserve some structure or just use getText() and accept it's compressed.
        // Or better, let's implement a simple reconstruction for pattern.

        gql.append(visitPattern(ctx.pattern()));

        if (ctx.whereClause() != null) {
            gql.append(" WHERE ").append(ctx.whereClause().getText());
        }

        if (ctx.returnClause() != null) {
            gql.append(" RETURN ").append(ctx.returnClause().expressionList().getText());
        }

        return gql.toString();
    }

    @Override
    public String visitPattern(NgqlParser.PatternContext ctx) {
        StringBuilder sb = new StringBuilder();
        sb.append(visitNodePattern(ctx.nodePattern(0)));
        for (int i = 0; i < ctx.relationshipPattern().size(); i++) {
            sb.append(visitRelationshipPattern(ctx.relationshipPattern(i)));
            sb.append(visitNodePattern(ctx.nodePattern(i + 1)));
        }
        return sb.toString();
    }

    @Override
    public String visitNodePattern(NgqlParser.NodePatternContext ctx) {
        StringBuilder sb = new StringBuilder("(");
        if (ctx.identifier() != null) {
            sb.append(ctx.identifier().getText());
        }
        if (ctx.label() != null) {
            sb.append(":").append(ctx.label().getText());
        }
        sb.append(")");
        return sb.toString();
    }

    @Override
    public String visitRelationshipPattern(NgqlParser.RelationshipPatternContext ctx) {
        // Check which alternative was matched by inspecting the text or tokens
        String text = ctx.getText();
        if (text.startsWith("-")) {
             // -[...] -> or - ->
             if (text.contains("[")) {
                 StringBuilder sb = new StringBuilder("-");
                 sb.append("[");
                 if (ctx.identifier() != null) sb.append(ctx.identifier().getText());
                 if (ctx.type() != null) sb.append(":").append(ctx.type().getText());
                 sb.append("]->");
                 return sb.toString();
             } else {
                 return "-->";
             }
        } else {
            // <-[...] - or < --
             if (text.contains("[")) {
                 StringBuilder sb = new StringBuilder("<-");
                 sb.append("[");
                 if (ctx.identifier() != null) sb.append(ctx.identifier().getText());
                 if (ctx.type() != null) sb.append(":").append(ctx.type().getText());
                 sb.append("]-");
                 return sb.toString();
             } else {
                 return "<--";
             }
        }
    }
}
