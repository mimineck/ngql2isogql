package com.example.converter;

import java.util.ArrayList;
import java.util.List;

public class GremlinAppender {
    private final StringBuilder sb = new StringBuilder();

    public GremlinAppender() {
        // Start with 'g'
        sb.append("g");
    }

    public GremlinAppender V() {
        sb.append(".V()");
        return this;
    }

    public GremlinAppender addV(String label) {
        sb.append(".addV(").append(quote(label)).append(")");
        return this;
    }

    public GremlinAppender addE(String label) {
        sb.append(".addE(").append(quote(label)).append(")");
        return this;
    }

    public GremlinAppender hasLabel(String label) {
        sb.append(".hasLabel(").append(quote(label)).append(")");
        return this;
    }

    public GremlinAppender has(String key, Object value) {
        sb.append(".has(").append(quote(key)).append(", ").append(formatValue(value)).append(")");
        return this;
    }

    public GremlinAppender has(String key, String operator, Object value) {
        String predicate = mapPredicate(operator, value);
        sb.append(".has(").append(quote(key)).append(", ").append(predicate).append(")");
        return this;
    }

    public GremlinAppender out(String... labels) {
        sb.append(".out(").append(formatLabels(labels)).append(")");
        return this;
    }

    public GremlinAppender in(String... labels) {
        sb.append(".in(").append(formatLabels(labels)).append(")");
        return this;
    }

    public GremlinAppender property(String key, Object value) {
        sb.append(".property(").append(quote(key)).append(", ").append(formatValue(value)).append(")");
        return this;
    }

    public GremlinAppender propertyId(Object value) {
        sb.append(".property(T.id, ").append(formatValue(value)).append(")");
        return this;
    }

    public GremlinAppender from(String v) {
         sb.append(".from(").append(v).append(")");
         return this;
    }

    public GremlinAppender to(String v) {
         sb.append(".to(").append(v).append(")");
         return this;
    }

    public GremlinAppender values(String... keys) {
        sb.append(".values(").append(formatLabels(keys)).append(")");
        return this;
    }

    public GremlinAppender elementMap(String... keys) {
        sb.append(".elementMap(").append(formatLabels(keys)).append(")");
        return this;
    }

    public GremlinAppender as(String label) {
        sb.append(".as(").append(quote(label)).append(")");
        return this;
    }

    public GremlinAppender select(String label) {
        sb.append(".select(").append(quote(label)).append(")");
        return this;
    }

    public GremlinAppender both(String... labels) {
        sb.append(".both(").append(formatLabels(labels)).append(")");
        return this;
    }

    public GremlinAppender repeat(String traversal) {
        sb.append(".repeat(").append(traversal).append(")");
        return this;
    }

    public GremlinAppender times(int n) {
        sb.append(".times(").append(n).append(")");
        return this;
    }

    public GremlinAppender emit() {
        sb.append(".emit()");
        return this;
    }

    public GremlinAppender range(int start, int end) {
        sb.append(".range(").append(start).append(", ").append(end).append(")");
        return this;
    }

    public String getGremlin() {
        return sb.toString();
    }

    // Helpers

    private String mapPredicate(String op, Object val) {
        String v = formatValue(val);
        return switch (op) {
            case "==" -> "P.eq(" + v + ")";
            case "!=" -> "P.neq(" + v + ")";
            case ">" -> "P.gt(" + v + ")";
            case ">=" -> "P.gte(" + v + ")";
            case "<" -> "P.lt(" + v + ")";
            case "<=" -> "P.lte(" + v + ")";
            default -> throw new IllegalArgumentException("Unknown operator: " + op);
        };
    }

    private String formatLabels(String... labels) {
        if (labels == null || labels.length == 0) return "";
        List<String> quoted = new ArrayList<>();
        for (String l : labels) quoted.add(quote(l));
        return String.join(", ", quoted);
    }

    public static String quote(String s) {
        return "'" + s + "'";
    }

    public static String formatValue(Object o) {
        if (o instanceof String) {
            return quote((String) o);
        }
        return String.valueOf(o);
    }

    public void appendRaw(String s) {
        sb.append(s);
    }
}
