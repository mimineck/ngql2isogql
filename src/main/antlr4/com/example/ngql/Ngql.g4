grammar Ngql;

root: query EOF;

query: matchClause? whereClause? returnClause?;

matchClause: 'MATCH' pattern (',' pattern)*;

pattern: nodePattern (relationshipPattern nodePattern)*;

nodePattern: '(' (variable)? (':' label)? ')';

relationshipPattern
    : '-[' (variable)? (':' label)? ']->' # RelRightWithBody
    | '<-[' (variable)? (':' label)? ']-' # RelLeftWithBody
    | '-[' (variable)? (':' label)? ']-'  # RelUndirWithBody
    | '--'                                # RelUndir
    | '-->'                               # RelRight
    | '<--'                               # RelLeft
    ;

whereClause: 'WHERE' expression;

returnClause: 'RETURN' expressionList;

expressionList: expression (',' expression)*;

expression
    : expression ('*' | '/' | '%') expression               # MulDivMod
    | expression ('+' | '-') expression                     # AddSub
    | expression ('==' | '!=' | '<' | '>' | '<=' | '>=') expression # Comparison
    | expression ('AND' | 'OR' | 'XOR') expression          # Logic
    | atom                                                  # AtomExpr
    ;

atom
    : '(' expression ')'        # ParenAtom
    | functionCall              # FuncAtom
    | propAccess                # PropAtom
    | variable                  # VarAtom
    | StringLiteral             # StringAtom
    | IntegerLiteral            # IntAtom
    ;

propAccess: variable '.' Identifier;
functionCall: Identifier '(' (expression (',' expression)*)? ')';
variable: Identifier;
label: Identifier;

Identifier: [a-zA-Z_] [a-zA-Z_0-9]*;
StringLiteral: '"' (~["\r\n] | '""')* '"' | '\'' (~['\r\n] | '\'\'')* '\'';
IntegerLiteral: [0-9]+;

WS: [ \t\r\n]+ -> skip;
