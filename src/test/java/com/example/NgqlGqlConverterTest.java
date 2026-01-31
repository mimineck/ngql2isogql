package com.example;

import com.example.ngql.NgqlLexer;
import com.example.ngql.NgqlParser;
import org.antlr.v4.runtime.CharStreams;
import org.antlr.v4.runtime.CommonTokenStream;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class NgqlGqlConverterTest {

    private String convert(String ngql) {
        NgqlLexer lexer = new NgqlLexer(CharStreams.fromString(ngql));
        CommonTokenStream tokens = new CommonTokenStream(lexer);
        NgqlParser parser = new NgqlParser(tokens);
        NgqlGqlConverter converter = new NgqlGqlConverter();
        return converter.visit(parser.root());
    }

    @Test
    public void testBasicMatch() {
        String ngql = "MATCH (v:player) RETURN v";
        String expected = "MATCH (v:player) RETURN v";
        assertEquals(expected, convert(ngql));
    }

    @Test
    public void testWhereEquality() {
        String ngql = "MATCH (v) WHERE v.id == 1 RETURN v";
        String expected = "MATCH (v) WHERE v.id = 1 RETURN v";
        assertEquals(expected, convert(ngql));
    }

    @Test
    public void testRelationships() {
        String ngql = "MATCH (a)-[:knows]->(b) RETURN a, b";
        String expected = "MATCH (a)-[:knows]->(b) RETURN a, b";
        assertEquals(expected, convert(ngql));
    }

    @Test
    public void testComplexRelationships() {
        String ngql = "MATCH (a)-[:knows]->(b)<-[:likes]-(c) RETURN a, b, c";
        String expected = "MATCH (a)-[:knows]->(b)<-[:likes]-(c) RETURN a, b, c";
        assertEquals(expected, convert(ngql));
    }

    @Test
    public void testMathAndLogic() {
         String ngql = "MATCH (n) WHERE n.age > 18 AND n.age < 100 RETURN n";
         String expected = "MATCH (n) WHERE n.age > 18 AND n.age < 100 RETURN n";
         assertEquals(expected, convert(ngql));
    }

    @Test
    public void testFunctionCall() {
        String ngql = "RETURN count(n)";
        String expected = "RETURN count(n)";
        assertEquals(expected, convert(ngql));
    }
}
