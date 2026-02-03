package com.example.ngql;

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
        String input = "MATCH (v:person) RETURN v";
        String expected = "MATCH (v:person) RETURN v";
        assertEquals(expected, convert(input));
    }

    @Test
    public void testMatchWithWhereAndEquality() {
        String input = "MATCH (p:person) WHERE p.name == \"Alice\" RETURN p";
        String expected = "MATCH (p:person) WHERE p.name = \"Alice\" RETURN p";
        assertEquals(expected, convert(input));
    }

    @Test
    public void testMatchWithWhereAndInequality() {
        String input = "MATCH (p:person) WHERE p.age >= 18 RETURN p.name";
        String expected = "MATCH (p:person) WHERE p.age >= 18 RETURN p.name";
        assertEquals(expected, convert(input));
    }

    @Test
    public void testEdgePattern() {
        String input = "MATCH (a)-[:knows]->(b) RETURN a, b";
        String expected = "MATCH (a)-[:knows]->(b) RETURN a, b";
        assertEquals(expected, convert(input));
    }

    @Test
    public void testComplexEdgePattern() {
        String input = "MATCH (a:person)-[e:knows]->(b:person) RETURN e";
        String expected = "MATCH (a:person)-[e:knows]->(b:person) RETURN e";
        assertEquals(expected, convert(input));
    }

    @Test
    public void testLogicalOperators() {
        String input = "MATCH (n) WHERE n.age > 20 AND n.age < 30 OR n.name == \"Bob\" RETURN n";
        String expected = "MATCH (n) WHERE n.age > 20 AND n.age < 30 OR n.name = \"Bob\" RETURN n";
        assertEquals(expected, convert(input));
    }
}
