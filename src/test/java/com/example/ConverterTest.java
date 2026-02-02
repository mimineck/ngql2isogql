package com.example;

import com.example.ngql.NgqlLexer;
import com.example.ngql.NgqlParser;
import org.antlr.v4.runtime.CharStreams;
import org.antlr.v4.runtime.CommonTokenStream;
import org.antlr.v4.runtime.tree.ParseTree;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ConverterTest {

    private String convert(String ngql) {
        NgqlLexer lexer = new NgqlLexer(CharStreams.fromString(ngql));
        CommonTokenStream tokens = new CommonTokenStream(lexer);
        NgqlParser parser = new NgqlParser(tokens);
        ParseTree tree = parser.ngql();

        NgqlGqlConverter converter = new NgqlGqlConverter();
        return converter.visit(tree);
    }

    @Test
    public void testBasicMatch() {
        String ngql = "MATCH (v:Player) RETURN v";
        String expected = "MATCH (v:Player) RETURN v";
        assertEquals(expected, convert(ngql));
    }

    @Test
    public void testMatchWithWhere() {
        String ngql = "MATCH (v:Player) WHERE v.age > 30 RETURN v";
        String expected = "MATCH (v:Player) WHERE v.age > 30 RETURN v";
        assertEquals(expected, convert(ngql));
    }

    @Test
    public void testRelationship() {
        String ngql = "MATCH (v:Player)-[:knows]->(u:Player) RETURN v, u";
        String expected = "MATCH (v:Player)-[:knows]->(u:Player) RETURN v, u";
        assertEquals(expected, convert(ngql));
    }

    @Test
    public void testOperatorConversion() {
        String ngql = "MATCH (v) WHERE v.name == \"John\" RETURN v";
        String expected = "MATCH (v) WHERE v.name = \"John\" RETURN v";
        assertEquals(expected, convert(ngql));
    }

    @Test
    public void testComplexPath() {
        String ngql = "MATCH (a)-[:knows]->(b)<-[:friend]-(c) RETURN a, c";
        String expected = "MATCH (a)-[:knows]->(b)<-[:friend]-(c) RETURN a, c";
        assertEquals(expected, convert(ngql));
    }
}
