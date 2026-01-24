grammar Ngql;

parse
    : statement EOF
    ;

statement
    : matchStatement
    ;

matchStatement
    : K_MATCH pattern whereClause? returnClause
    ;

pattern
    : pathPattern (',' pathPattern)*
    ;

pathPattern
    : nodePattern (edgePattern nodePattern)*
    ;

nodePattern
    : '(' (variable=IDENTIFIER)? (':' label=IDENTIFIER)? ')'
    ;

edgePattern
    : '-' '[' (variable=IDENTIFIER)? (':' label=IDENTIFIER)? ']' '->'
    ;

whereClause
    : K_WHERE expression
    ;

returnClause
    : K_RETURN returnList
    ;

returnList
    : returnItem (',' returnItem)*
    ;

returnItem
    : expression (K_AS IDENTIFIER)?
    ;

expression
    : IDENTIFIER
    | IDENTIFIER '.' IDENTIFIER
    | STRING
    | INT
    | expression operator expression
    | '(' expression ')'
    ;

operator
    : '=' | '>' | '<' | '>=' | '<=' | '!=' | K_AND | K_OR
    ;

K_MATCH: 'MATCH' | 'match';
K_RETURN: 'RETURN' | 'return';
K_WHERE: 'WHERE' | 'where';
K_AS: 'AS' | 'as';
K_AND: 'AND' | 'and';
K_OR: 'OR' | 'or';

IDENTIFIER: [a-zA-Z_][a-zA-Z0-9_]*;
STRING: '"' (~'"')* '"' | '\'' (~'\'')* '\'';
INT: [0-9]+;
WS: [ \t\r\n]+ -> skip;
