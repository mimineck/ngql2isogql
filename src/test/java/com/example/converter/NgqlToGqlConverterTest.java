package com.example.converter;

import com.example.ngql.NgqlLexer;
import com.example.ngql.NgqlParser;
import org.antlr.v4.runtime.CharStreams;
import org.antlr.v4.runtime.CommonTokenStream;
import org.antlr.v4.runtime.tree.ParseTree;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class NgqlToGqlConverterTest {

    private String convert(String ngql) {
        NgqlLexer lexer = new NgqlLexer(CharStreams.fromString(ngql));
        CommonTokenStream tokens = new CommonTokenStream(lexer);
        NgqlParser parser = new NgqlParser(tokens);
        ParseTree tree = parser.parse();

        if (parser.getNumberOfSyntaxErrors() > 0) {
            throw new RuntimeException("Syntax error in test case: " + ngql);
        }

        NgqlToGqlConverter converter = new NgqlToGqlConverter();
        return converter.visit(tree);
    }

    @Test
    public void testBasicMatch() {
        String input = "MATCH (v:Tag) RETURN v";
        String expected = "MATCH (v:Tag) RETURN v";
        Assertions.assertEquals(expected, convert(input));
    }

    @Test
    public void testMatchWithWhere() {
        String input = "MATCH (v:Player) WHERE v.age > 30 RETURN v";
        String expected = "MATCH (v:Player) WHERE v.age > 30 RETURN v";
        Assertions.assertEquals(expected, convert(input));
    }

    @Test
    public void testPathPattern() {
        String input = "MATCH (src)-[:follow]->(dst) RETURN src, dst";
        String expected = "MATCH (src)-[:follow]->(dst) RETURN src, dst";
        Assertions.assertEquals(expected, convert(input));
    }

    @Test
    public void testAlias() {
        String input = "MATCH (v:Tag) RETURN v.name AS tagName";
        String expected = "MATCH (v:Tag) RETURN v.name AS tagName";
        Assertions.assertEquals(expected, convert(input));
    }

    @Test
    public void testComplexWhere() {
         String input = "MATCH (v:Tag) WHERE v.age > 18 AND v.type = \"User\" RETURN v";
         String expected = "MATCH (v:Tag) WHERE v.age > 18 AND v.type = \"User\" RETURN v";
         Assertions.assertEquals(expected, convert(input));
    }
}
