package com.example;

import com.example.converter.NgqlToGqlConverter;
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
            // Default sample for demonstration
            ngql = "GO FROM \"player100\" OVER follow WHERE $$.degree > 80 YIELD $$.name";
            System.out.println("No input provided. Using sample nGQL:");
            System.out.println(ngql);
            System.out.println("--------------------------------------------------");
        }

        try {
            String gql = convert(ngql);
            System.out.println("Converted ISO-GQL:");
            System.out.println(gql);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static String convert(String ngql) {
        NgqlLexer lexer = new NgqlLexer(CharStreams.fromString(ngql));
        CommonTokenStream tokens = new CommonTokenStream(lexer);
        NgqlParser parser = new NgqlParser(tokens);
        ParseTree tree = parser.root();

        NgqlToGqlConverter converter = new NgqlToGqlConverter();
        return converter.visit(tree);
    }
}
