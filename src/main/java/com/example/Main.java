package com.example;

import com.example.ngql.NgqlLexer;
import com.example.ngql.NgqlParser;
import org.antlr.v4.runtime.CharStreams;
import org.antlr.v4.runtime.CommonTokenStream;
import org.antlr.v4.runtime.tree.ParseTree;

public class Main {
    public static void main(String[] args) {
        String ngql = "";
        if (args.length > 0) {
            ngql = args[0];
        } else {
            // Default example
            ngql = "MATCH (v:player) WHERE v.age == 30 RETURN v";
        }

        System.out.println("Input nGQL: " + ngql);

        NgqlLexer lexer = new NgqlLexer(CharStreams.fromString(ngql));
        CommonTokenStream tokens = new CommonTokenStream(lexer);
        NgqlParser parser = new NgqlParser(tokens);
        ParseTree tree = parser.root();

        NgqlGqlConverter converter = new NgqlGqlConverter();
        String gql = converter.visit(tree);

        System.out.println("Output GQL: " + gql);
    }
}
