package com.example.converter;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class NgqlConverterTest {

    @Test
    public void testMatch() {
        NgqlConverter converter = new NgqlConverter();
        String ngql = "MATCH (n:Person) RETURN n.name";
        String gql = converter.convert(ngql);
        assertEquals("MATCH (n IS Person) RETURN n.name", gql);
    }

    @Test
    public void testMatchWhere() {
        NgqlConverter converter = new NgqlConverter();
        String ngql = "MATCH (n:Person) WHERE n.age > 20 RETURN n";
        String gql = converter.convert(ngql);
        assertEquals("MATCH (n IS Person) WHERE n.age > 20 RETURN n", gql);
    }

    @Test
    public void testGoFromId() {
        NgqlConverter converter = new NgqlConverter();
        String ngql = "GO FROM \"100\" OVER follow";
        String gql = converter.convert(ngql);
        assertEquals("MATCH (src)-[follow:follow]->(dst) WHERE src.id IN (\"100\")", gql);
    }

    @Test
    public void testGoFromMultipleIds() {
        NgqlConverter converter = new NgqlConverter();
        String ngql = "GO FROM \"1\", \"2\" OVER follow";
        String gql = converter.convert(ngql);
        assertEquals("MATCH (src)-[follow:follow]->(dst) WHERE src.id IN (\"1\", \"2\")", gql);
    }

    @Test
    public void testGoReversely() {
        NgqlConverter converter = new NgqlConverter();
        String ngql = "GO FROM \"1\" OVER follow REVERSELY";
        String gql = converter.convert(ngql);
        assertEquals("MATCH (src)<-[follow:follow]-(dst) WHERE src.id IN (\"1\")", gql);
    }

    @Test
    public void testGoYield() {
         NgqlConverter converter = new NgqlConverter();
         String ngql = "GO FROM \"1\" OVER follow YIELD follow.prop";
         String gql = converter.convert(ngql);
         assertEquals("MATCH (src)-[follow:follow]->(dst) WHERE src.id IN (\"1\") RETURN follow.prop", gql);
    }

    @Test
    public void testGoWhere() {
         NgqlConverter converter = new NgqlConverter();
         String ngql = "GO FROM \"1\" OVER follow WHERE follow.prop > 0";
         String gql = converter.convert(ngql);
         assertEquals("MATCH (src)-[follow:follow]->(dst) WHERE src.id IN (\"1\") AND (follow.prop > 0)", gql);
    }
}
