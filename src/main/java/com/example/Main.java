package com.example;

import com.example.converter.NgqlGqlConverter;
import com.example.ngql.NgqlLexer;
import com.example.ngql.NgqlParser;
import org.antlr.v4.runtime.CharStreams;
import org.antlr.v4.runtime.CommonTokenStream;
import org.antlr.v4.runtime.tree.ParseTree;

public class Main {
    public static void main(String[] args) {
        String ngqlQuery = "MATCH (v:Player) WHERE v.age > 30 AND v.active == true RETURN v.name, v.age";
        if (args.length > 0) {
            ngqlQuery = args[0];
        }

        System.out.println("Input nGQL: " + ngqlQuery);

        try {
            NgqlLexer lexer = new NgqlLexer(CharStreams.fromString(ngqlQuery));
            CommonTokenStream tokens = new CommonTokenStream(lexer);
            NgqlParser parser = new NgqlParser(tokens);

            ParseTree tree = parser.ngql();

            NgqlGqlConverter converter = new NgqlGqlConverter();
            String gqlQuery = converter.visit(tree);

            System.out.println("Output GQL: " + gqlQuery);
        } catch (Exception e) {
            System.err.println("Error parsing/converting query: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
