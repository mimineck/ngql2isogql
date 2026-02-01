package com.example.converter;

import com.example.ngql.NgqlLexer;
import com.example.ngql.NgqlParser;
import org.antlr.v4.runtime.CharStreams;
import org.antlr.v4.runtime.CommonTokenStream;
import org.antlr.v4.runtime.tree.ParseTree;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class NgqlGqlConverterTest {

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
        String input = "MATCH (n:Person) RETURN n.name";
        String expected = "MATCH (n:Person) RETURN n.name";
        assertEquals(expected, convert(input));
    }

    @Test
    public void testWhereEquality() {
        String input = "MATCH (n) WHERE n.age == 30 RETURN n";
        String expected = "MATCH (n) WHERE n.age = 30 RETURN n";
        assertEquals(expected, convert(input));
    }

    @Test
    public void testWhereLogic() {
        String input = "MATCH (n) WHERE n.age > 20 AND n.type == 'A' RETURN n";
        String expected = "MATCH (n) WHERE n.age > 20 AND n.type = 'A' RETURN n";
        assertEquals(expected, convert(input));
    }

    @Test
    public void testWhereLogicAlternateSymbols() {
        String input = "MATCH (n) WHERE n.age > 20 && n.type == 'A' || n.active == true RETURN n";
        String expected = "MATCH (n) WHERE n.age > 20 AND n.type = 'A' OR n.active = true RETURN n";
        assertEquals(expected, convert(input));
    }

    @Test
    public void testEdgePattern() {
        String input = "MATCH (a)-[:KNOWS]->(b) RETURN a, b";
        String expected = "MATCH (a)-[:KNOWS]->(b) RETURN a, b";
        assertEquals(expected, convert(input));
    }

    @Test
    public void testComplexPattern() {
        String input = "MATCH (a)-[e:KNOWS]->(b)<-[:FRIEND]-(c) RETURN c";
        String expected = "MATCH (a)-[e:KNOWS]->(b)<-[:FRIEND]-(c) RETURN c";
        assertEquals(expected, convert(input));
    }

    @Test
    public void testReturnAlias() {
        String input = "MATCH (n) RETURN n.age AS Age";
        String expected = "MATCH (n) RETURN n.age AS Age";
        assertEquals(expected, convert(input));
    }
}
