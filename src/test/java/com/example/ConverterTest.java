package com.example;

import com.example.ngql.NgqlLexer;
import com.example.ngql.NgqlParser;
import org.antlr.v4.runtime.CharStreams;
import org.antlr.v4.runtime.CommonTokenStream;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class ConverterTest {

    private String convert(String ngql) {
        NgqlLexer lexer = new NgqlLexer(CharStreams.fromString(ngql));
        CommonTokenStream tokens = new CommonTokenStream(lexer);
        NgqlParser parser = new NgqlParser(tokens);
        NgqlGqlConverter converter = new NgqlGqlConverter();
        return converter.visit(parser.ngql());
    }

    @Test
    public void testBasicMatch() {
        String input = "MATCH (v:Tag)";
        String expected = "MATCH (v:Tag)";
        assertEquals(expected, convert(input));
    }

    @Test
    public void testMatchReturn() {
        String input = "MATCH (p:Person) RETURN p";
        String expected = "MATCH (p:Person) RETURN p";
        assertEquals(expected, convert(input));
    }

    @Test
    public void testWhereEqualityConversion() {
        String input = "MATCH (v) WHERE v.age == 30";
        String expected = "MATCH (v) WHERE v.age = 30";
        assertEquals(expected, convert(input));
    }

    @Test
    public void testComplexExpression() {
        String input = "MATCH (v) WHERE v.age > 20 AND v.name == 'John'";
        String expected = "MATCH (v) WHERE v.age > 20 AND v.name = 'John'";
        assertEquals(expected, convert(input));
    }

    @Test
    public void testRelationship() {
        String input = "MATCH (src)-[:edge]->(dst)";
        String expected = "MATCH (src)-[:edge]->(dst)";
        assertEquals(expected, convert(input));
    }
}
