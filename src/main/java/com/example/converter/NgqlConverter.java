package com.example.converter;

import com.example.ngql.NgqlLexer;
import com.example.ngql.NgqlParser;
import org.antlr.v4.runtime.CharStreams;
import org.antlr.v4.runtime.CommonTokenStream;
import org.antlr.v4.runtime.tree.ParseTree;

public class NgqlConverter {

    public String convert(String ngql) {
        NgqlLexer lexer = new NgqlLexer(CharStreams.fromString(ngql));
        CommonTokenStream tokens = new CommonTokenStream(lexer);
        NgqlParser parser = new NgqlParser(tokens);

        // Use the 'query' entry point
        ParseTree tree = parser.query();

        NgqlToGqlVisitor visitor = new NgqlToGqlVisitor();
        return visitor.visit(tree);
    }
}
