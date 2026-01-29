# nGQL to ISO-GQL Converter

This project is a Java-based converter that parses Nebula Graph Query Language (nGQL) and transforms it into ISO-GQL (Graph Query Language).

## Requirements

*   Java 21
*   Maven 3.6+

## Features

*   Parses basic nGQL statements:
    *   `MATCH` clauses
    *   `WHERE` clauses
    *   `RETURN` clauses
*   Converts nGQL syntax to ISO-GQL standard (e.g., `==` to `=`).

## Build

To build the project and generate the parser:

```bash
mvn clean package
```

## Run

To run the application:

```bash
mvn exec:java -Dexec.mainClass="com.example.Main"
```

You can then enter nGQL queries in the console.

Example input:
```
MATCH (v:Person) WHERE v.name == "Alice" RETURN v
```

Example output:
```
ISO-GQL: MATCH (v:Person) WHERE v.name = "Alice" RETURN v
```

## Testing

To run the unit tests:

```bash
mvn test
```
