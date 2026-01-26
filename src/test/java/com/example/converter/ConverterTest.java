package com.example.converter;

import com.example.ngql.NgqlLexer;
import com.example.ngql.NgqlParser;
import org.antlr.v4.runtime.CharStreams;
import org.antlr.v4.runtime.CommonTokenStream;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class ConverterTest {

    private String convert(String ngql) {
        NgqlLexer lexer = new NgqlLexer(CharStreams.fromString(ngql));
        CommonTokenStream tokens = new CommonTokenStream(lexer);
        NgqlParser parser = new NgqlParser(tokens);
        NgqlParser.Ngql_statementContext tree = parser.ngql_statement();
        NgqlToGremlinVisitor visitor = new NgqlToGremlinVisitor();
        return visitor.visit(tree);
    }

    @Test
    public void testSimpleMatch() {
        String ngql = "MATCH (n:person)";
        String expected = "g.V().hasLabel('person').as('n')";
        assertEquals(expected, convert(ngql));
    }

    @Test
    public void testMatchWithWhere() {
        String ngql = "MATCH (n:person) WHERE n.age > 30";
        String expected = "g.V().hasLabel('person').as('n').select('n').has('age', P.gt(30))";
        assertEquals(expected, convert(ngql));
    }

    @Test
    public void testInsertVertex() {
        String ngql = "INSERT VERTEX person(name, age) VALUES \"1\":(\"Tom\", 20)";
        String expected = "g.addV('person').property(T.id, '1').property('name', 'Tom').property('age', 20)";
        assertEquals(expected, convert(ngql));
    }

    @Test
    public void testMatchWhereAnd() {
        String ngql = "MATCH (n:person) WHERE n.age > 30 AND n.name == 'Tom'";
        String expected = "g.V().hasLabel('person').as('n').select('n').has('age', P.gt(30)).select('n').has('name', P.eq('Tom'))";
        assertEquals(expected, convert(ngql));
    }

    @Test
    public void testMultiReturn() {
        String ngql = "MATCH (n:person)-[]->(m:movie) RETURN n, m";
        String expected = "g.V().hasLabel('person').as('n').out().hasLabel('movie').as('m').project('n', 'm').by(select('n')).by(select('m'))";
        assertEquals(expected, convert(ngql));
    }

    @Test
    public void testInsertEdge() {
        String ngql = "INSERT EDGE knows(weight) VALUES \"1\"->\"2\":(0.5)";
        String expected = "g.V('1').addE('knows').to(__.V('2')).property('weight', 0.5)";
        assertEquals(expected, convert(ngql));
    }

    @Test
    public void testGoSimple() {
        String ngql = "GO FROM \"1\" OVER follow YIELD name";
        String expected = "g.V('1').out('follow').values('name')";
        assertEquals(expected, convert(ngql));
    }

    @Test
    public void testGoSteps() {
        String ngql = "GO 3 STEPS FROM \"1\" OVER follow YIELD name";
        String expected = "g.V('1').repeat(out('follow')).times(3).values('name')";
        assertEquals(expected, convert(ngql));
    }

    @Test
    public void testGoReversely() {
        String ngql = "GO FROM \"1\" OVER follow REVERSELY YIELD name";
        String expected = "g.V('1').in('follow').values('name')";
        assertEquals(expected, convert(ngql));
    }

    @Test
    public void testGoVariableSteps() {
        String ngql = "GO 1 TO 3 STEPS FROM \"1\" OVER follow YIELD name";
        String expected = "g.V('1').repeat(out('follow')).emit().times(3).values('name')";
        assertEquals(expected, convert(ngql));
    }

    @Test
    public void testGoWithWhere() {
        String ngql = "GO FROM \"1\" OVER follow WHERE person.age > 18 YIELD name";
        String expected = "g.V('1').out('follow').has('age', P.gt(18)).values('name')";
        assertEquals(expected, convert(ngql));
    }
}
