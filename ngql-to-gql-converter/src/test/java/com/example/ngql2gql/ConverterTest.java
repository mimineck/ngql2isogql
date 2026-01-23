package com.example.ngql2gql;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ConverterTest {

    @Test
    public void testGoFromSingleId() {
        String input = "GO FROM \"p1\" OVER follow";
        String expected = "MATCH (n)-[e:follow]->(m) WHERE id(n) = \"p1\" RETURN m";
        assertEquals(expected, Main.convert(input));
    }

    @Test
    public void testGoFromMultipleIds() {
        String input = "GO FROM \"p1\", \"p2\" OVER follow";
        String expected = "MATCH (n)-[e:follow]->(m) WHERE id(n) IN [\"p1\", \"p2\"] RETURN m";
        assertEquals(expected, Main.convert(input));
    }

    @Test
    public void testGoWithYield() {
        String input = "GO FROM \"p1\" OVER follow YIELD follow.prop";
        String expected = "MATCH (n)-[e:follow]->(m) WHERE id(n) = \"p1\" RETURN follow.prop";
        assertEquals(expected, Main.convert(input));
    }

    @Test
    public void testMatchSimple() {
        String input = "MATCH (n) RETURN n";
        String expected = "MATCH (n) RETURN n";
        assertEquals(expected, Main.convert(input));
    }

    @Test
    public void testMatchPath() {
        String input = "MATCH (n)-[:knows]->(m) RETURN m";
        String expected = "MATCH (n)-[:knows]->(m) RETURN m";
        assertEquals(expected, Main.convert(input));
    }
}
