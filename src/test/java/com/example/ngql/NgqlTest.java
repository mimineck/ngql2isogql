package com.example.ngql;

import org.antlr.v4.runtime.CharStreams;
import org.antlr.v4.runtime.CommonTokenStream;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class NgqlTest {

    private String convert(String input) {
        NgqlLexer lexer = new NgqlLexer(CharStreams.fromString(input));
        CommonTokenStream tokens = new CommonTokenStream(lexer);
        NgqlParser parser = new NgqlParser(tokens);
        NgqlGqlConverter converter = new NgqlGqlConverter();
        return converter.visit(parser.ngql());
    }

    @Test
    public void testBasicMatch() {
        String input = "MATCH (v:Person) RETURN v.name";
        String expected = "MATCH (v:Person) RETURN v.name";
        assertEquals(expected, convert(input));
    }

    @Test
    public void testEqualityConversion() {
        String input = "MATCH (v) WHERE v.age == 30 RETURN v";
        String expected = "MATCH (v) WHERE v.age = 30 RETURN v";
        assertEquals(expected, convert(input));
    }

    @Test
    public void testRelationship() {
        String input = "MATCH (a)-[:knows]->(b) RETURN b";
        String expected = "MATCH (a)-[:knows]->(b) RETURN b";
        assertEquals(expected, convert(input));
    }
}
