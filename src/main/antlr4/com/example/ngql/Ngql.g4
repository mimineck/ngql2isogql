grammar Ngql;

// Parser Rules

ngql: statement EOF;

statement: matchClause whereClause? returnClause;

matchClause: K_MATCH patternList;

patternList: pattern (',' pattern)*;

pattern: nodePattern (edgePattern nodePattern)*;

nodePattern: '(' (variable=ID)? (':' label=ID)? ')';

edgePattern: '-' '[' (variable=ID)? (':' label=ID)? ']' '-' '>'   # directedEdge
           | '<' '-' '[' (variable=ID)? (':' label=ID)? ']' '-'   # inverseEdge
           | '-' '[' (variable=ID)? (':' label=ID)? ']' '-'       # undirectedEdge
           ;

whereClause: K_WHERE expression;

returnClause: K_RETURN returnList;

returnList: returnItem (',' returnItem)*;

returnItem: expression (K_AS alias=ID)?;

expression
    : '(' expression ')'                                       # parenExpr
    | atom                                                     # atomExpr
    | propAccess                                               # propAccessExpr
    | left=expression op=(EQ | NEQ | GT | LT | GTE | LTE) right=expression # comparisonExpr
    | left=expression op=(AND | K_AND) right=expression                    # logicalAndExpr
    | left=expression op=(OR | K_OR) right=expression                      # logicalOrExpr
    ;

atom
    : variable=ID
    | literal
    ;

propAccess: variable=ID '.' property=ID;

literal: STRING_LITERAL
       | INTEGER_LITERAL
       | BOOLEAN_LITERAL
       ;

// Lexer Rules

K_MATCH: 'MATCH';
K_WHERE: 'WHERE';
K_RETURN: 'RETURN' | 'YIELD';
K_AS: 'AS';
K_AND: 'AND';
K_OR: 'OR';

// Logical Operators
AND: '&&';
OR: '||';

// Comparison Operators
EQ: '==';
NEQ: '!=';
GT: '>';
LT: '<';
GTE: '>=';
LTE: '<=';

BOOLEAN_LITERAL: 'TRUE' | 'FALSE' | 'true' | 'false';

ID: [a-zA-Z_] [a-zA-Z0-9_]*;

INTEGER_LITERAL: [0-9]+;

STRING_LITERAL: '"' (~["\r\n] | '\\"')* '"'
              | '\'' (~['\r\n] | '\\\'')* '\''
              ;

WS: [ \t\r\n]+ -> skip;
