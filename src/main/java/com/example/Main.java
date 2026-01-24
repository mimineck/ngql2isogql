package com.example;

import com.example.converter.NgqlToGqlConverter;
import com.example.ngql.NgqlLexer;
import com.example.ngql.NgqlParser;
import org.antlr.v4.runtime.CharStreams;
import org.antlr.v4.runtime.CommonTokenStream;
import org.antlr.v4.runtime.tree.ParseTree;

public class Main {
    public static void main(String[] args) {
        String ngql = "MATCH (v:Player) WHERE v.age > 30 RETURN v";
        if (args.length > 0) {
            ngql = args[0];
        }

        System.out.println("Input nGQL: " + ngql);

        NgqlLexer lexer = new NgqlLexer(CharStreams.fromString(ngql));
        CommonTokenStream tokens = new CommonTokenStream(lexer);
        NgqlParser parser = new NgqlParser(tokens);
        ParseTree tree = parser.parse();

        if (parser.getNumberOfSyntaxErrors() > 0) {
            System.err.println("Parsing failed with " + parser.getNumberOfSyntaxErrors() + " errors.");
            return;
        }

        NgqlToGqlConverter converter = new NgqlToGqlConverter();
        String gql = converter.visit(tree);

        System.out.println("Output ISO-GQL: " + gql);
    }
}
