package com.example;

import com.example.ngql.NgqlLexer;
import com.example.ngql.NgqlParser;
import com.example.ngql.NgqlGqlConverter;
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
            input = "MATCH (v:Player)-[:teammate]->(u:Player) WHERE v.age == 30 RETURN v.name, u.name";
        }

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
