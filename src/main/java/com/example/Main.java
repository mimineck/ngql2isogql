package com.example;

import com.example.ngql.NgqlGqlConverter;
import com.example.ngql.NgqlLexer;
import com.example.ngql.NgqlParser;
import org.antlr.v4.runtime.CharStreams;
import org.antlr.v4.runtime.CommonTokenStream;
import org.antlr.v4.runtime.tree.ParseTree;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("Enter nGQL query (or 'exit' to quit):");
        Scanner scanner = new Scanner(System.in);

        while (scanner.hasNextLine()) {
            String line = scanner.nextLine();
            if ("exit".equalsIgnoreCase(line.trim())) {
                break;
            }
            if (line.trim().isEmpty()) {
                continue;
            }

            try {
                String gql = convert(line);
                System.out.println("ISO-GQL: " + gql);
            } catch (Exception e) {
                System.err.println("Error parsing query: " + e.getMessage());
                e.printStackTrace();
            }
            System.out.println("\nEnter nGQL query (or 'exit' to quit):");
        }
    }

    public static String convert(String ngql) {
        NgqlLexer lexer = new NgqlLexer(CharStreams.fromString(ngql));
        CommonTokenStream tokens = new CommonTokenStream(lexer);
        NgqlParser parser = new NgqlParser(tokens);
        ParseTree tree = parser.query();

        NgqlGqlConverter converter = new NgqlGqlConverter();
        return converter.visit(tree);
    }
}
