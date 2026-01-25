package com.example.converter;

import com.example.ngql.NgqlLexer;
import com.example.ngql.NgqlParser;
import org.antlr.v4.runtime.CharStreams;
import org.antlr.v4.runtime.CommonTokenStream;
import org.antlr.v4.runtime.tree.ParseTree;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class NgqlToGqlConverterTest {

    private String convert(String ngql) {
        NgqlLexer lexer = new NgqlLexer(CharStreams.fromString(ngql));
        CommonTokenStream tokens = new CommonTokenStream(lexer);
        NgqlParser parser = new NgqlParser(tokens);
        ParseTree tree = parser.root();

        NgqlToGqlConverter converter = new NgqlToGqlConverter();
        return converter.visit(tree);
    }

    @Test
    public void testGoStatement() {
        String ngql = "GO FROM \"v1\", \"v2\" OVER follow WHERE $$.degree > 80 YIELD $$.name";
        String gql = convert(ngql);

        System.out.println("Input: " + ngql);
        System.out.println("Output: " + gql);

        assertTrue(gql.contains("MATCH (src)-[:follow]->(dst)"));
        assertTrue(gql.contains("id(src) IN [\"v1\", \"v2\"]"));
        assertTrue(gql.contains("dst.degree > 80"));
        assertTrue(gql.contains("RETURN dst.name"));
    }

    @Test
    public void testGoStatementWithAdditionalWhere() {
        String ngql = "GO FROM \"v1\" OVER follow WHERE $$.age > 20 AND $$.active == true YIELD $$.name";
        String gql = convert(ngql);

        System.out.println("Input: " + ngql);
        System.out.println("Output: " + gql);

        assertTrue(gql.contains("dst.age > 20"));
        assertTrue(gql.contains("AND dst.active = true"));
    }

    @Test
    public void testMatchStatement() {
        String ngql = "MATCH (v:player) WHERE v.age > 30 RETURN v.name";
        String gql = convert(ngql);

        System.out.println("Input: " + ngql);
        System.out.println("Output: " + gql);

        assertTrue(gql.contains("MATCH (v:player)"));
        assertTrue(gql.contains("WHERE v.age > 30"));
        assertTrue(gql.contains("RETURN v.name"));
    }

    @Test
    public void testMatchPath() {
        String ngql = "MATCH (a:player)-[e:follow]->(b:player) WHERE a.name == \"Tim\" RETURN b.name AS friend";
        String gql = convert(ngql);

        System.out.println("Input: " + ngql);
        System.out.println("Output: " + gql);

        assertTrue(gql.contains("MATCH (a:player)-[e:follow]->(b:player)"));
        assertTrue(gql.contains("WHERE a.name = \"Tim\""));
        assertTrue(gql.contains("RETURN b.name AS friend"));
    }
}
