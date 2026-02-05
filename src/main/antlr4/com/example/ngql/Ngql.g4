grammar Ngql;

// @header package declaration is omitted because antlr4-maven-plugin infers it from the directory structure
// (src/main/antlr4/com/example/ngql -> package com.example.ngql).
// Adding it explicitly causes a duplicate package statement in generated files.

// Parser Rules
ngql: statement EOF;

statement: matchStatement;

matchStatement: K_MATCH matchPattern (K_WHERE expression)? K_RETURN returnList;

matchPattern: nodePattern (relationshipPattern nodePattern)*;

nodePattern: '(' (varRef=IDENTIFIER)? (':' lblRef=IDENTIFIER)? ')';

relationshipPattern
    : '-' '[' (varRef=IDENTIFIER)? (':' lblRef=IDENTIFIER)? ']' '-' '>' # directedEdge
    | '-' '[' (varRef=IDENTIFIER)? (':' lblRef=IDENTIFIER)? ']' '-'     # undirectedEdge
    | '<' '-' '[' (varRef=IDENTIFIER)? (':' lblRef=IDENTIFIER)? ']' '-' # reverseEdge
    ;

expression
    : expression op=(EQ | NEQ | LT | GT | LE | GE) expression # comparisonExpr
    | expression op=(K_AND | K_OR) expression # logicalExpr
    | propAccess # propAccessExpr
    | literal # literalExpr
    | varRef=IDENTIFIER # variableExpr
    | '(' expression ')' # parenExpr
    ;

propAccess: varRef=IDENTIFIER '.' prop=IDENTIFIER;

returnList: expression (',' expression)*;

literal
    : STRING_LITERAL
    | INT_LITERAL
    ;

// Lexer Rules
K_MATCH: 'MATCH';
K_WHERE: 'WHERE';
K_RETURN: 'RETURN' | 'YIELD';
K_AND: 'AND';
K_OR: 'OR';

EQ: '==';
NEQ: '!=';
LT: '<';
GT: '>';
LE: '<=';
GE: '>=';

IDENTIFIER: [a-zA-Z_] [a-zA-Z0-9_]*;
INT_LITERAL: [0-9]+;
STRING_LITERAL: '"' ( '\\' . | ~["\\\r\n] )* '"' | '\'' ( '\\' . | ~['\\\r\n] )* '\'';

WS: [ \t\r\n]+ -> skip;
