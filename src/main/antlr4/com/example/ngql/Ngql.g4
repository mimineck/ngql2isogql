grammar Ngql;

// Parser Rules
query
    : statement EOF
    ;

statement
    : match_statement
    | go_statement
    ;

match_statement
    : K_MATCH pattern where_clause? return_clause
    ;

go_statement
    : K_GO step_clause? from_clause over_clause where_clause? yield_clause?
    ;

// MATCH components
pattern
    : path_pattern (',' path_pattern)*
    ;

path_pattern
    : vertex_pattern (edge_pattern vertex_pattern)*
    ;

vertex_pattern
    : '(' (variable=ID)? (':' label=ID)? ')'
    ;

edge_pattern
    : '-' '[' (variable=ID)? (':' label=ID)? ']' '-' '>'  # ForwardEdge
    | '<' '-' '[' (variable=ID)? (':' label=ID)? ']' '-'  # BackwardEdge
    | '-' '[' (variable=ID)? (':' label=ID)? ']' '-'      # UndirectedEdge
    ;

// GO components
step_clause
    : INTEGER K_STEPS
    ;

from_clause
    : K_FROM (vertex_id_list | variable=ID)
    ;

vertex_id_list
    : STRING (',' STRING)*
    ;

over_clause
    : K_OVER edge_type_list (K_REVERSELY)?
    ;

edge_type_list
    : ID (',' ID)*
    ;

// Common clauses
where_clause
    : K_WHERE expression
    ;

return_clause
    : K_RETURN result_column (',' result_column)*
    ;

yield_clause
    : K_YIELD result_column (',' result_column)*
    ;

result_column
    : expression (K_AS alias=ID)?
    ;

expression
    : atom                                      # AtomExpr
    | expression op=('*'|'/'|'%') expression    # MultiplicativeExpr
    | expression op=('+'|'-') expression        # AdditiveExpr
    | expression op=('=='|'!='|'>'|'>='|'<'|'<=') expression # RelationalExpr
    | expression K_AND expression               # AndExpr
    | expression K_OR expression                # OrExpr
    | '(' expression ')'                        # ParenExpr
    ;

atom
    : ID                    # IdentifierAtom
    | ID '.' ID             # PropertyAccessAtom
    | STRING                # StringAtom
    | INTEGER               # IntegerAtom
    | BOOLEAN               # BooleanAtom
    ;

// Lexer Rules
fragment A: [a-zA-Z];
fragment D: [0-9];

K_MATCH: [mM][aA][tT][cC][hH];
K_RETURN: [rR][eE][tT][uU][rR][nN];
K_WHERE: [wW][hH][eE][rR][eE];
K_GO: [gG][oO];
K_FROM: [fF][rR][oO][mM];
K_OVER: [oO][vV][eE][rR];
K_STEPS: [sS][tT][eE][pP][sS];
K_REVERSELY: [rR][eE][vV][eE][rR][sS][eE][lL][yY];
K_YIELD: [yY][iI][eE][lL][dD];
K_AS: [aA][sS];
K_AND: [aA][nN][dD];
K_OR: [oO][rR];
K_XOR: [xX][oO][rR];
K_TRUE: [tT][rR][uU][eE];
K_FALSE: [fF][aA][lL][sS][eE];

ID: [a-zA-Z_][a-zA-Z0-9_]*;
STRING: '"' (~'"' | '\\"')* '"' | '\'' (~'\'' | '\\\'')* '\'';
INTEGER: [0-9]+;
BOOLEAN: K_TRUE | K_FALSE;

WS: [ \t\r\n]+ -> skip;
