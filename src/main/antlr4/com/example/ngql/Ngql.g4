grammar Ngql;

ngql: statement EOF;

statement: matchClause whereClause? returnClause?;

matchClause: K_MATCH pattern (',' pattern)*;

pattern: pathPattern;

pathPattern: nodePattern (edgePattern nodePattern)*;

nodePattern: '(' (varRef=identifier)? (':' lblRef=identifier)? ')';

edgePattern: '-' '[' (varRef=identifier)? (':' lblRef=identifier)? ']' '->'
           | '<-' '[' (varRef=identifier)? (':' lblRef=identifier)? ']' '-'
           | '-' '[' (varRef=identifier)? (':' lblRef=identifier)? ']' '-'
           ;

whereClause: K_WHERE expression;

returnClause: K_RETURN expression (',' expression)*;

expression
    : '(' expression ')'                                      # ParenthesizedExpr
    | expression op=('*'|'/'|'%') expression                  # MultiplicativeExpr
    | expression op=('+'|'-') expression                      # AdditiveExpr
    | expression op=('=='|'='|'!='|'<>'|'<'|'<='|'>'|'>=') expression # RelationalExpr
    | expression K_AND expression                             # AndExpr
    | expression K_OR expression                              # OrExpr
    | atom                                                    # AtomExpr
    ;

atom
    : propAccess
    | variable
    | literal
    ;

propAccess: identifier '.' identifier;
variable: identifier;

literal
    : STRING_LITERAL
    | INTEGER_LITERAL
    | BOOLEAN_LITERAL
    ;

identifier: ID;

// Keywords
K_MATCH: 'MATCH' | 'match';
K_WHERE: 'WHERE' | 'where';
K_RETURN: 'RETURN' | 'return';
K_AND: 'AND' | 'and';
K_OR: 'OR' | 'or';

// Lexer Rules
STRING_LITERAL: '"' ( '\\' . | ~["\\\r\n] )* '"' | '\'' ( '\\' . | ~['\\\r\n] )* '\'';
INTEGER_LITERAL: [0-9]+;
BOOLEAN_LITERAL: 'true' | 'false' | 'TRUE' | 'FALSE';
ID: [a-zA-Z_] [a-zA-Z0-9_]*;

WS: [ \t\r\n]+ -> skip;
