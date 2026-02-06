package com.example;

import com.example.ngql.NgqlGqlConverter;
import com.example.ngql.NgqlLexer;
import com.example.ngql.NgqlParser;
import org.antlr.v4.runtime.CharStreams;
import org.antlr.v4.runtime.CommonTokenStream;
import org.antlr.v4.runtime.tree.ParseTree;

public class Main {
    public static void main(String[] args) {
        if (args.length < 1) {
            System.err.println("Usage: java com.example.Main <ngql-query>");
            System.exit(1);
        }
        String input = args[0];
        System.out.println("Input nGQL: " + input);

        NgqlLexer lexer = new NgqlLexer(CharStreams.fromString(input));
        CommonTokenStream tokens = new CommonTokenStream(lexer);
        NgqlParser parser = new NgqlParser(tokens);

        ParseTree tree = parser.ngql();

        NgqlGqlConverter converter = new NgqlGqlConverter();
        String gql = converter.visit(tree);

        System.out.println("Output GQL: " + gql);
    }
}
