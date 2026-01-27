grammar Ngql;

// Parser Rules

root
    : statement EOF
    ;

statement
    : matchStatement
    ;

matchStatement
    : MATCH matchPattern (whereClause)? returnClause
    ;

matchPattern
    : pathPattern (COMMA pathPattern)*
    ;

pathPattern
    : nodePattern (edgePattern nodePattern)*
    ;

nodePattern
    : LPAREN (variable)? (colon label)? (whereClause)? RPAREN
    ;

edgePattern
    : DASH LBRACKET (variable)? (colon label)? (whereClause)? RBRACKET ARROW
    | ARROW LBRACKET (variable)? (colon label)? (whereClause)? RBRACKET DASH
    | DASH LBRACKET (variable)? (colon label)? (whereClause)? RBRACKET DASH
    | LBRACKET (variable)? (colon label)? (whereClause)? RBRACKET ARROW // Allow implicit start dash? usually not standard but maybe nGQL?
    | DASH (variable)? (colon label)? (whereClause)? DASH
    | ARROW
    ;

whereClause
    : WHERE expression
    ;

returnClause
    : RETURN expressionList
    ;

expressionList
    : expression (COMMA expression)*
    ;

expression
    : expression operator expression
    | LPAREN expression RPAREN
    | variable DOT identifier
    | variable
    | literal
    ;

label
    : identifier
    ;

variable
    : identifier
    ;

colon
    : COLON
    ;

operator
    : GT | LT | EQ | GTE | LTE | NEQ | AND | OR
    ;

literal
    : STRING_LITERAL
    | INT_LITERAL
    ;

identifier
    : IDENTIFIER
    ;


// Lexer Rules

MATCH: 'MATCH';
RETURN: 'RETURN';
WHERE: 'WHERE';
AND: 'AND';
OR: 'OR';

LPAREN: '(';
RPAREN: ')';
LBRACKET: '[';
RBRACKET: ']';
ARROW: '->' | '<-';
DASH: '-';
COMMA: ',';
COLON: ':';
DOT: '.';

GT: '>';
LT: '<';
EQ: '==';
GTE: '>=';
LTE: '<=';
NEQ: '!=';

IDENTIFIER: [a-zA-Z_][a-zA-Z0-9_]*;
INT_LITERAL: [0-9]+;
STRING_LITERAL: '"' (~'"')* '"' | '\'' (~'\'')* '\'';

WS: [ \t\r\n]+ -> skip;
