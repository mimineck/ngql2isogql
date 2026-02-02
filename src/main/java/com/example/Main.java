package com.example;

import com.example.ngql.NgqlLexer;
import com.example.ngql.NgqlParser;
import org.antlr.v4.runtime.CharStreams;
import org.antlr.v4.runtime.CommonTokenStream;
import org.antlr.v4.runtime.tree.ParseTree;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("Enter nGQL query (end with EOF or Ctrl+D):");

        // Use Scanner to read input
        try (Scanner scanner = new Scanner(System.in)) {
            if (scanner.hasNextLine()) {
                StringBuilder inputBuilder = new StringBuilder();
                while (scanner.hasNextLine()) {
                    inputBuilder.append(scanner.nextLine()).append("\n");
                }
                String input = inputBuilder.toString();

                if (input.trim().isEmpty()) {
                    System.out.println("No input provided.");
                    return;
                }

                NgqlLexer lexer = new NgqlLexer(CharStreams.fromString(input));
                CommonTokenStream tokens = new CommonTokenStream(lexer);
                NgqlParser parser = new NgqlParser(tokens);

                ParseTree tree = parser.ngql();

                NgqlGqlConverter converter = new NgqlGqlConverter();
                String gql = converter.visit(tree);

                System.out.println("\nConverted ISO-GQL:");
                System.out.println(gql);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
