grammar Ngql;

// Parser Rules

ngql: statement EOF;

statement: matchClause whereClause? returnClause?;

matchClause: K_MATCH pattern;

pattern: pathPattern (',' pathPattern)*;

pathPattern: nodePattern (relationshipPattern nodePattern)*;

nodePattern: '(' (variable=IDENTIFIER)? (':' label=IDENTIFIER)? (mapLiteral)? ')';

relationshipPattern: '-' '[' (variable=IDENTIFIER)? (':' label=IDENTIFIER)? (mapLiteral)? ']' '-' '>'
                   | '<' '-' '[' (variable=IDENTIFIER)? (':' label=IDENTIFIER)? (mapLiteral)? ']' '-'
                   | '-' '[' (variable=IDENTIFIER)? (':' label=IDENTIFIER)? (mapLiteral)? ']' '-'; // Undirected? nGQL usually directed.

whereClause: K_WHERE expression;

returnClause: K_RETURN expression (',' expression)*;

expression:
      logicalOrExpr
    ;

logicalOrExpr:
      logicalAndExpr (K_OR logicalAndExpr)*
    ;

logicalAndExpr:
      relationalExpr (K_AND relationalExpr)*
    ;

relationalExpr:
      additiveExpr (operator=(EQ | NEQ | LT | GT | LE | GE) additiveExpr)*
    ;

additiveExpr:
      multiplicativeExpr (operator=(PLUS | MINUS) multiplicativeExpr)*
    ;

multiplicativeExpr:
      atom (operator=(STAR | DIV) atom)*
    ;

atom:
      '(' expression ')'          # parenthesizedExpr
    | IDENTIFIER                  # variable
    | STRING_LITERAL              # stringLiteral
    | INTEGER_LITERAL             # integerLiteral
    | IDENTIFIER '.' IDENTIFIER   # propAccess
    ;

mapLiteral: '{' (mapEntry (',' mapEntry)*)? '}';
mapEntry: IDENTIFIER ':' expression;

// Lexer Rules

K_MATCH: 'MATCH' | 'match';
K_RETURN: 'RETURN' | 'return';
K_WHERE: 'WHERE' | 'where';
K_AND: 'AND' | 'and';
K_OR: 'OR' | 'or';

EQ: '==';
NEQ: '!=';
LT: '<';
GT: '>';
LE: '<=';
GE: '>=';

PLUS: '+';
MINUS: '-';
STAR: '*';
DIV: '/';

IDENTIFIER: [a-zA-Z_] [a-zA-Z0-9_]*;
STRING_LITERAL: '"' (~["\r\n] | '""')* '"' | '\'' (~['\r\n] | '\'\'')* '\'';
INTEGER_LITERAL: [0-9]+;

WS: [ \t\r\n]+ -> skip;
