package com.example.ngql;

import com.example.Main;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class NgqlGqlConverterTest {

    @Test
    public void testBasicConversion() {
        String ngql = "MATCH (v:Person) WHERE v.name == \"Alice\" RETURN v";
        String expected = "MATCH (v:Person) WHERE v.name = \"Alice\" RETURN v";
        String result = Main.convert(ngql);
        assertEquals(expected, result);
    }

    @Test
    public void testComplexConversion() {
        String ngql = "MATCH (p:Player), (t:Team) WHERE p.age > 25 RETURN p, t";
        String expected = "MATCH (p:Player), (t:Team) WHERE p.age > 25 RETURN p, t";
        String result = Main.convert(ngql);
        assertEquals(expected, result);
    }

    @Test
    public void testOperators() {
        String ngql = "MATCH (v) WHERE v.score == 100 RETURN v";
        String expected = "MATCH (v) WHERE v.score = 100 RETURN v";
        assertEquals(expected, Main.convert(ngql));
    }
}
