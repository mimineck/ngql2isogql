grammar Ngql;

// Parser Rules

ngql: statement EOF;

statement: matchClause whereClause? returnClause?;

matchClause: K_MATCH pattern;

pattern: nodePattern;

nodePattern: '(' (varRef=identifier)? (':' lblRef=identifier)? ')';

whereClause: K_WHERE expression;

returnClause: K_RETURN expressionList;

expressionList: expression (',' expression)*;

expression
    : left=expression bop=('*'|'/'|'%') right=expression      # Multiplicative
    | left=expression bop=('+'|'-') right=expression          # Additive
    | left=expression bop=('==' | '!=' | '>' | '>=' | '<' | '<=') right=expression # Relational
    | left=expression K_AND right=expression                  # And
    | left=expression K_OR right=expression                   # Or
    | atom                                                    # AtomExpr
    ;

atom
    : '(' expression ')'        # ParenExpr
    | identifier                # Variable
    | identifier '.' identifier # PropAccess
    | integer                   # IntegerLiteral
    | stringLiteral             # StringLiteralExpr
    ;

identifier: ID;
integer: INT;
stringLiteral: STRING_LITERAL;

// Lexer Rules

K_MATCH: 'MATCH';
K_WHERE: 'WHERE';
K_RETURN: 'RETURN';
K_AND: 'AND';
K_OR: 'OR';
K_XOR: 'XOR';

ID: [a-zA-Z_][a-zA-Z0-9_]*;
INT: [0-9]+;
STRING_LITERAL: '"' ( '\\' . | ~["\\\r\n] )* '"' | '\'' ( '\\' . | ~['\\\r\n] )* '\'';
WS: [ \t\r\n]+ -> skip;
