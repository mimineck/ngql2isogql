grammar Ngql;

query: matchClause whereClause? returnClause? EOF;

matchClause: MATCH pattern (',' pattern)*;

pattern: nodePattern (relationshipPattern nodePattern)*;

nodePattern: '(' (variable=IDENTIFIER)? (':' label=IDENTIFIER)? (properties)? ')';

relationshipPattern: '-' '[' (variable=IDENTIFIER)? (':' type=IDENTIFIER)? (properties)? ']' '->'
                   | '<-' '[' (variable=IDENTIFIER)? (':' type=IDENTIFIER)? (properties)? ']' '-'
                   | '-' '[' (variable=IDENTIFIER)? (':' type=IDENTIFIER)? (properties)? ']' '-'
                   | '-->' | '<--' | '--';

properties: '{' property (',' property)* '}';
property: key=IDENTIFIER ':' value=expression;

whereClause: WHERE expression;

returnClause: RETURN returnItem (',' returnItem)*;
returnItem: expression ( AS IDENTIFIER )?;

expression
    : '(' expression ')'                        # ParenthesizedExpression
    | expression op=('*'|'/'|'%') expression    # MultiplicativeExpression
    | expression op=('+'|'-') expression        # AdditiveExpression
    | expression op=('=='|'='|'!='|'<>'|'<'|'<='|'>'|'>=') expression # ComparisonExpression
    | expression AND expression                 # AndExpression
    | expression OR expression                  # OrExpression
    | atom                                      # AtomExpression
    ;

atom
    : IDENTIFIER                                # Variable
    | IDENTIFIER '.' IDENTIFIER                 # PropertyAccess
    | STRING                                    # StringLiteral
    | INTEGER                                   # IntegerLiteral
    | BOOLEAN                                   # BooleanLiteral
    ;

// Lexer rules
MATCH: 'MATCH' | 'match';
WHERE: 'WHERE' | 'where';
RETURN: 'RETURN' | 'return';
AND: 'AND' | 'and';
OR: 'OR' | 'or';
AS: 'AS' | 'as';
TRUE: 'TRUE' | 'true';
FALSE: 'FALSE' | 'false';

IDENTIFIER: [a-zA-Z_][a-zA-Z0-9_]*;
STRING: '"' (~'"')* '"' | '\'' (~'\'')* '\'';
INTEGER: [0-9]+;
BOOLEAN: TRUE | FALSE;

WS: [ \t\r\n]+ -> skip;
