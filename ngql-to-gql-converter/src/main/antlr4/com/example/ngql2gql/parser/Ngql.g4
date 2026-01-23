grammar Ngql;

parse
    : statement EOF
    ;

statement
    : goStatement
    | matchStatement
    ;

goStatement
    : K_GO K_FROM idList K_OVER edgeList (K_WHERE whereClause)? (K_YIELD yieldClause)?
    ;

matchStatement
    : K_MATCH pattern (K_WHERE whereClause)? (K_RETURN returnClause)?
    ;

idList : STRING (',' STRING)* ;
edgeList : identifier (',' identifier)* ;

pattern : nodePattern (relationshipPattern nodePattern)* ;
nodePattern : '(' (identifier)? (':' label)? ')' ;
relationshipPattern
    : '-' '[' (identifier)? (':' type)? ']' '->'
    | '<-' '[' (identifier)? (':' type)? ']' '-'
    | '-' '-' '>'
    | '<' '-' '-'
    ;
label : identifier ;
type : identifier ;

whereClause : expression ;
returnClause : expressionList ;
yieldClause : expressionList ;

expressionList : expression (',' expression)* ;
expression
    : STRING
    | INTEGER
    | functionCall
    | identifier ('.' identifier)*
    ;

functionCall : identifier '(' expressionList? ')' ;

identifier : ID ;

// Keywords (case insensitive typically, but simplied here)
K_GO : 'GO' ;
K_FROM : 'FROM' ;
K_OVER : 'OVER' ;
K_WHERE : 'WHERE' ;
K_YIELD : 'YIELD' ;
K_MATCH : 'MATCH' ;
K_RETURN : 'RETURN' ;

STRING : '"' .*? '"' | '\'' .*? '\'' ;
INTEGER : [0-9]+ ;
ID : [a-zA-Z_][a-zA-Z0-9_]* ;

WS : [ \t\r\n]+ -> skip ;
