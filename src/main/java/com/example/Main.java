package com.example;

import com.example.ngql.NgqlLexer;
import com.example.ngql.NgqlParser;
import org.antlr.v4.runtime.CharStreams;
import org.antlr.v4.runtime.CommonTokenStream;
import org.antlr.v4.runtime.tree.ParseTree;

public class Main {
    public static void main(String[] args) {
        String input = "MATCH (v:Player)-[:plays]->(t:Team) WHERE v.age == 30 RETURN v, t";
        if (args.length > 0) {
            input = args[0];
        }

        System.out.println("Input nGQL: " + input);

        NgqlLexer lexer = new NgqlLexer(CharStreams.fromString(input));
        CommonTokenStream tokens = new CommonTokenStream(lexer);
        NgqlParser parser = new NgqlParser(tokens);

        ParseTree tree = parser.ngql();

        NgqlGqlConverter converter = new NgqlGqlConverter();
        String output = converter.visit(tree);

        System.out.println("Output ISO-GQL: " + output);
    }
}
