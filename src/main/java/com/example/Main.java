package com.example;

public class Main {
    public static void main(String[] args) {
        String query = "MATCH (v:Person) WHERE v.age == 30 RETURN v";
        if (args.length > 0) {
            query = args[0];
        }

        System.out.println("Input nGQL: " + query);
        NgqlGqlConverter converter = new NgqlGqlConverter();
        String gql = converter.convert(query);
        System.out.println("Output GQL: " + gql);
    }
}
