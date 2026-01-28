package com.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class NgqlGqlConverterTest {

    private final NgqlGqlConverter converter = new NgqlGqlConverter();

    @Test
    public void testSimpleMatch() {
        String input = "MATCH (n:Person)";
        String expected = "MATCH (n:Person)";
        assertEquals(expected, converter.convert(input));
    }

    @Test
    public void testMatchWhereReturn() {
        String input = "MATCH (n:Person) WHERE n.age > 20 RETURN n";
        String expected = "MATCH (n:Person) WHERE n.age > 20 RETURN n";
        assertEquals(expected, converter.convert(input));
    }

    @Test
    public void testEqualityConversion() {
        String input = "MATCH (n) WHERE n.name == \"Alice\" RETURN n";
        String expected = "MATCH (n) WHERE n.name = \"Alice\" RETURN n";
        assertEquals(expected, converter.convert(input));
    }

    @Test
    public void testComplexRelationship() {
        String input = "MATCH (a)-[:KNOWS]->(b)";
        String expected = "MATCH (a)-[:KNOWS]->(b)";
        assertEquals(expected, converter.convert(input));
    }

    @Test
    public void testProperties() {
        String input = "MATCH (n {name: \"Bob\", age: 30})";
        String expected = "MATCH (n {name: \"Bob\", age: 30})";
        assertEquals(expected, converter.convert(input));
    }
}
