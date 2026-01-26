package com.example;

import com.example.converter.NgqlToGremlinVisitor;
import com.example.ngql.NgqlLexer;
import com.example.ngql.NgqlParser;
import org.antlr.v4.runtime.CharStreams;
import org.antlr.v4.runtime.CommonTokenStream;

public class Main {
    public static void main(String[] args) {
        String ngql = "MATCH (n:player) WHERE n.age > 30 RETURN n";
        if (args.length > 0) {
            ngql = args[0];
        }

        System.out.println("Input nGQL: " + ngql);

        NgqlLexer lexer = new NgqlLexer(CharStreams.fromString(ngql));
        CommonTokenStream tokens = new CommonTokenStream(lexer);
        NgqlParser parser = new NgqlParser(tokens);

        NgqlParser.Ngql_statementContext tree = parser.ngql_statement();

        NgqlToGremlinVisitor visitor = new NgqlToGremlinVisitor();
        String gremlin = visitor.visit(tree);

        System.out.println("Output Gremlin: " + gremlin);
    }
}
