package com.example.ngql2gql;

import com.example.ngql2gql.parser.NgqlLexer;
import com.example.ngql2gql.parser.NgqlParser;
import org.antlr.v4.runtime.CharStreams;
import org.antlr.v4.runtime.CommonTokenStream;
import org.antlr.v4.runtime.tree.ParseTree;

public class Main {
    public static void main(String[] args) {
        String input;
        if (args.length > 0) {
            input = args[0];
        } else {
            // Default example
            input = "GO FROM \"player100\" OVER follow";
        }

        System.out.println("Input nGQL: " + input);
        try {
            String gql = convert(input);
            System.out.println("Output GQL: " + gql);
        } catch (Exception e) {
            System.err.println("Error converting: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public static String convert(String ngql) {
        NgqlLexer lexer = new NgqlLexer(CharStreams.fromString(ngql));
        CommonTokenStream tokens = new CommonTokenStream(lexer);
        NgqlParser parser = new NgqlParser(tokens);

        // Add error listener? For now default is fine, it prints to stderr.

        ParseTree tree = parser.parse();
        NgqlToGqlConverter converter = new NgqlToGqlConverter();
        return converter.visit(tree);
    }
}
