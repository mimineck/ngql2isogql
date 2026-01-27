package com.example;

import com.example.converter.NgqlGqlConverter;
import com.example.ngql.NgqlLexer;
import com.example.ngql.NgqlParser;
import org.antlr.v4.runtime.CharStreams;
import org.antlr.v4.runtime.CommonTokenStream;
import org.antlr.v4.runtime.tree.ParseTree;

public class Main {
    public static void main(String[] args) {
        String input;
        if (args.length > 0) {
            input = args[0];
        } else {
            // Default sample query
            input = "MATCH (v:Player)-[e:follow]->(v2:Player) WHERE v.age > 30 RETURN v.name";
        }

        System.out.println("Input nGQL: " + input);

        NgqlLexer lexer = new NgqlLexer(CharStreams.fromString(input));
        CommonTokenStream tokens = new CommonTokenStream(lexer);
        NgqlParser parser = new NgqlParser(tokens);

        ParseTree tree = parser.root(); // Start parsing at root rule

        NgqlGqlConverter converter = new NgqlGqlConverter();
        String gql = converter.visit(tree);

        System.out.println("Output ISO-GQL: " + gql);
    }
}
