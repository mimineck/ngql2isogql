package com.example.converter;

import com.example.ngql.NgqlLexer;
import com.example.ngql.NgqlParser;
import org.antlr.v4.runtime.CharStreams;
import org.antlr.v4.runtime.CommonTokenStream;
import org.antlr.v4.runtime.tree.ParseTree;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class NgqlGqlConverterTest {

    private String convert(String input) {
        NgqlLexer lexer = new NgqlLexer(CharStreams.fromString(input));
        CommonTokenStream tokens = new CommonTokenStream(lexer);
        NgqlParser parser = new NgqlParser(tokens);
        ParseTree tree = parser.ngql();
        NgqlGqlConverter converter = new NgqlGqlConverter();
        return converter.visit(tree);
    }

    @Test
    public void testBasicMatch() {
        String input = "MATCH (v:Player) RETURN v";
        String expected = "MATCH (v:Player) RETURN v";
        assertEquals(expected, convert(input));
    }

    @Test
    public void testMatchWhere() {
        String input = "MATCH (v) WHERE v.age > 30 RETURN v";
        String expected = "MATCH (v) WHERE v.age > 30 RETURN v";
        assertEquals(expected, convert(input));
    }

    @Test
    public void testEqualityConversion() {
        String input = "MATCH (v) WHERE v.name == \"John\" RETURN v";
        String expected = "MATCH (v) WHERE v.name = \"John\" RETURN v";
        assertEquals(expected, convert(input));
    }

    @Test
    public void testEdgePattern() {
        String input = "MATCH (a)-[e:knows]->(b) RETURN e";
        String expected = "MATCH (a)-[e:knows]->(b) RETURN e";
        assertEquals(expected, convert(input));
    }

    @Test
    public void testComplexQuery() {
        String input = "MATCH (a:Person)-[e:follows]->(b:Person) WHERE a.age >= 18 AND b.age < 30 RETURN a.name, b.name";
        String expected = "MATCH (a:Person)-[e:follows]->(b:Person) WHERE a.age >= 18 AND b.age < 30 RETURN a.name, b.name";
        assertEquals(expected, convert(input));
    }
}
