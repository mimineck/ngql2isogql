package com.example.converter;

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
    public void testBasicNodeMatch() {
        String ngql = "MATCH (n) RETURN n";
        String expected = "MATCH (n) RETURN n";
        assertEquals(expected, convert(ngql));
    }

    @Test
    public void testNodeWithLabelAndWhere() {
        String ngql = "MATCH (n:Person) WHERE n.age > 10 RETURN n";
        String expected = "MATCH (n:Person) WHERE n.age > 10 RETURN n";
        assertEquals(expected, convert(ngql));
    }

    @Test
    public void testDirectedEdge() {
        String ngql = "MATCH (a)-[e]->(b) RETURN e";
        String expected = "MATCH (a)-[e]->(b) RETURN e";
        assertEquals(expected, convert(ngql));
    }

    @Test
    public void testReverseEdge() {
        String ngql = "MATCH (a)<-[e]-(b) RETURN e";
        // My converter normalizes <-[e]-
        String expected = "MATCH (a)<-[e]-(b) RETURN e";
        assertEquals(expected, convert(ngql));
    }

    @Test
    public void testUndirectedEdge() {
        String ngql = "MATCH (a)-[e]-(b) RETURN e";
        String expected = "MATCH (a)-[e]-(b) RETURN e";
        assertEquals(expected, convert(ngql));
    }

    @Test
    public void testComplexQuery() {
        String ngql = "MATCH (p:Player)-[f:follow]->(p2:Player) WHERE p.age > 30 RETURN p.name, p2.name";
        String expected = "MATCH (p:Player)-[f:follow]->(p2:Player) WHERE p.age > 30 RETURN p.name, p2.name";
        assertEquals(expected, convert(ngql));
    }

    @Test
    public void testEqualityOperator() {
        String ngql = "MATCH (n) WHERE n.name == 'Alice' RETURN n";
        String expected = "MATCH (n) WHERE n.name = 'Alice' RETURN n";
        assertEquals(expected, convert(ngql));
    }
}
