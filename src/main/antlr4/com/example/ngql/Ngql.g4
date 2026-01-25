grammar Ngql;

// Parser Rules

root
    : statement EOF
    ;

statement
    : goStatement
    | matchStatement
    ;

goStatement
    : K_GO K_FROM vertexIdList K_OVER edgeType (K_WHERE whereClause)? (K_YIELD yieldClause)?
    ;

matchStatement
    : K_MATCH pattern (K_WHERE whereClause)? (K_RETURN returnClause)?
    ;

vertexIdList
    : vertexId (',' vertexId)*
    ;

vertexId
    : STRING
    | INT
    ;

edgeType
    : IDENTIFIER
    ;

pattern
    : patternPart (',' patternPart)*
    ;

patternPart
    : vertexPattern (edgePattern vertexPattern)*
    ;

vertexPattern
    : '(' (variable=IDENTIFIER)? (':' label=IDENTIFIER)? ')'
    ;

edgePattern
    : MINUS '[' (variable=IDENTIFIER)? (':' label=IDENTIFIER)? ']' ARROW
    | LARROW '[' (variable=IDENTIFIER)? (':' label=IDENTIFIER)? ']' MINUS
    ;

whereClause
    : expression
    ;

yieldClause
    : yieldItem (',' yieldItem)*
    ;

returnClause
    : yieldItem (',' yieldItem)*
    ;

yieldItem
    : expression (K_AS alias=IDENTIFIER)?
    ;

expression
    : propAccess                                               # propAccessExpr
    | STRING                                                   # stringExpr
    | INT                                                      # intExpr
    | IDENTIFIER                                               # identifierExpr
    | DOLLAR DOLLAR                                            # dollarDollarExpr
    | '(' expression ')'                                       # parenExpr
    | expression (EQ | NEQ | GT | LT | GTE | LTE) expression  # comparisonExpr
    | expression (K_AND | K_OR | AND | OR) expression         # logicExpr
    ;

propAccess
    : (expressionAtom) '.' IDENTIFIER
    ;

expressionAtom
    : IDENTIFIER
    | DOLLAR DOLLAR
    ;

// Lexer Rules

K_GO: 'GO' | 'go';
K_FROM: 'FROM' | 'from';
K_OVER: 'OVER' | 'over';
K_WHERE: 'WHERE' | 'where';
K_YIELD: 'YIELD' | 'yield';
K_MATCH: 'MATCH' | 'match';
K_RETURN: 'RETURN' | 'return';
K_AS: 'AS' | 'as';

K_AND: 'AND' | 'and';
K_OR: 'OR' | 'or';

DOLLAR: '$';
EQ: '==';
NEQ: '!=';
GT: '>';
LT: '<';
GTE: '>=';
LTE: '<=';
AND: '&&';
OR: '||';

LPAREN: '(';
RPAREN: ')';
LBRACKET: '[';
RBRACKET: ']';
COMMA: ',';
DOT: '.';
ARROW: '->';
LARROW: '<-';
MINUS: '-';

IDENTIFIER: [a-zA-Z_] [a-zA-Z0-9_]*;
STRING: '"' (~'"')* '"' | '\'' (~'\'')* '\'';
INT: [0-9]+;

WS: [ \t\r\n]+ -> skip;
