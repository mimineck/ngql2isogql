grammar Ngql;

ngql: statement EOF;

statement
    : matchClause whereClause? returnClause?
    ;

matchClause
    : 'MATCH' pattern
    ;

pattern
    : nodePattern (relationshipPattern nodePattern)*
    ;

nodePattern
    : '(' (variable=identifier)? (':' label=identifier)? ')'
    ;

relationshipPattern
    : '-' '[' (variable=identifier)? (':' type=identifier)? ']' '->'
    ;

whereClause
    : 'WHERE' expression
    ;

returnClause
    : 'RETURN' expressionList
    ;

expressionList
    : expression (',' expression)*
    ;

expression
    : expression op=('*' | '/' | '%') expression       # Multiplicative
    | expression op=('+' | '-') expression             # Additive
    | expression op=('==' | '!=' | '>' | '<' | '>=' | '<=') expression # Relational
    | expression op='AND' expression                   # LogicalAnd
    | expression op='OR' expression                    # LogicalOr
    | atom                                             # AtomExpr
    ;

atom
    : identifier '.' identifier            # PropAccess
    | variable=identifier                  # Variable
    | integerLiteral                       # Integer
    | stringLiteral                        # String
    | '(' expression ')'                   # Parenthesized
    ;

identifier
    : ID
    ;

integerLiteral
    : INT
    ;

stringLiteral
    : STRING
    ;

ID  : [a-zA-Z_] [a-zA-Z0-9_]* ;
INT : [0-9]+ ;
STRING : '"' .*? '"' | '\'' .*? '\'' ;
WS  : [ \t\r\n]+ -> skip ;
