package com.example;

import com.example.converter.NgqlConverter;

public class Main {
    public static void main(String[] args) {
        if (args.length == 0) {
            System.out.println("Usage: java com.example.Main \"<ngql-query>\"");
            return;
        }

        String ngql = args[0];
        NgqlConverter converter = new NgqlConverter();
        try {
            String gql = converter.convert(ngql);
            System.out.println("Original nGQL: " + ngql);
            System.out.println("Converted GQL: " + gql);
        } catch (Exception e) {
            System.err.println("Error converting query: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
