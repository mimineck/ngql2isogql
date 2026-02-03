grammar Ngql;

ngql: statement EOF;

statement: matchClause whereClause? returnClause?;

matchClause: K_MATCH pattern;

pattern: nodePattern (edgePattern nodePattern)*;

nodePattern: '(' (variable)? (':' label)? ')';

edgePattern: '-' ( '[' (variable)? (':' label)? ']' )? '->';

whereClause: K_WHERE expression;

returnClause: K_RETURN expressionList;

expressionList: expression (',' expression)*;

expression
    : atom                                          # atomExpr
    | propAccess                                    # propAccessExpr
    | expression op=(EQ | NEQ | LT | GT | LE | GE) expression # relationalExpr
    | expression op=K_AND expression                # logicalAndExpr
    | expression op=K_OR expression                 # logicalOrExpr
    ;

atom: variable | stringLiteral | intLiteral;

propAccess: variable '.' Identifier;

variable: Identifier;
label: Identifier;
stringLiteral: StringLiteral;
intLiteral: IntLiteral;

// Keywords
K_MATCH: 'MATCH' | 'match';
K_RETURN: 'RETURN' | 'return';
K_WHERE: 'WHERE' | 'where';
K_AND: 'AND' | 'and' | '&&';
K_OR: 'OR' | 'or' | '||';

// Operators
EQ: '==' | '=';
NEQ: '!=' | '<>';
LT: '<';
GT: '>';
LE: '<=';
GE: '>=';

// Lexer rules
Identifier: [a-zA-Z_] [a-zA-Z0-9_]*;
StringLiteral: '"' (~["\r\n] | '""')* '"' | '\'' (~['\r\n] | '\'\'')* '\'';
IntLiteral: [0-9]+;

WS: [ \t\r\n]+ -> skip;
