grammar Ngql;

// Parser Rules
query
    : matchClause whereClause? returnClause? EOF
    ;

matchClause
    : K_MATCH pattern (',' pattern)*
    ;

pattern
    : nodePattern
    ;

nodePattern
    : '(' (variable = identifier)? (':' label = identifier)? ')'
    ;

whereClause
    : K_WHERE expression
    ;

returnClause
    : K_RETURN expression (',' expression)*
    ;

expression
    : identifier '.' identifier       # propertyAccess
    | identifier                      # variable
    | STRING                          # stringLiteral
    | INT                             # integerLiteral
    | expression op=('==' | '>' | '<' | '>=' | '<=' | '!=') expression # comparisonExpression
    | '(' expression ')'              # parenExpression
    ;

identifier
    : ID
    ;

// Lexer Rules
K_MATCH : 'MATCH' ;
K_WHERE : 'WHERE' ;
K_RETURN : 'RETURN' ;

ID  : [a-zA-Z_] [a-zA-Z0-9_]* ;
INT : [0-9]+ ;
STRING : '"' .*? '"' ;
WS  : [ \t\r\n]+ -> skip ;
