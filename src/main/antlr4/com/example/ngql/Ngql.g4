grammar Ngql;

// Root
ngql_statement
    : statement EOF
    ;

statement
    : match_statement
    | insert_vertex_statement
    | insert_edge_statement
    | go_statement
    ;

// MATCH
match_statement
    : 'MATCH' path_pattern_list (where_clause)? (return_clause)?
    ;

path_pattern_list
    : path_pattern (',' path_pattern)*
    ;

path_pattern
    : vertex_pattern (edge_pattern vertex_pattern)*
    ;

vertex_pattern
    : '(' (variable_name)? (':' label_name)? ')'
    ;

edge_pattern
    : '-' '[' (variable_name)? (':' label_list)? ']' '->'
    | '<-' '[' (variable_name)? (':' label_list)? ']' '-'
    ;

label_list
    : label_name ('|' label_name)*
    ;

where_clause
    : 'WHERE' expression
    ;

return_clause
    : 'RETURN' return_item_list
    ;

return_item_list
    : return_item (',' return_item)*
    ;

return_item
    : expression ('AS' variable_name)?
    ;

// INSERT VERTEX
insert_vertex_statement
    : 'INSERT' 'VERTEX' label_name '(' property_name_list ')' 'VALUES' value_list
    ;

// INSERT EDGE
insert_edge_statement
    : 'INSERT' 'EDGE' label_name '(' property_name_list ')' 'VALUES' edge_value_list
    ;

property_name_list
    : property_name (',' property_name)*
    ;

value_list
    : value_entry (',' value_entry)*
    ;

value_entry
    : vertex_id ':' '(' constant_list ')'
    ;

edge_value_list
    : edge_value_entry (',' edge_value_entry)*
    ;

edge_value_entry
    : vertex_id '->' vertex_id ':' '(' constant_list ')'
    ;

constant_list
    : constant (',' constant)*
    ;

// GO
go_statement
    : 'GO' (step_clause)? 'FROM' id_list 'OVER' label_list (direction)? (where_clause)? 'YIELD' yield_item_list
    ;

step_clause
    : (INTEGER 'TO')? INTEGER 'STEPS'
    ;

id_list
    : vertex_id (',' vertex_id)*
    ;

direction
    : 'REVERSELY' | 'BIDIRECT'
    ;

yield_item_list
    : yield_item (',' yield_item)*
    ;

yield_item
    : expression ('AS' variable_name)?
    ;

// Expressions
expression
    : property_lookup                                       # ExprPropLookup
    | constant                                              # ExprConstant
    | variable_name                                         # ExprVar
    | '(' expression ')'                                    # ExprParens
    | expression comparison_operator expression             # ExprComparison
    | expression logical_operator expression                # ExprLogic
    ;

property_lookup
    : variable_name '.' property_name
    ;

comparison_operator
    : '==' | '!=' | '>' | '>=' | '<' | '<='
    ;

logical_operator
    : 'AND' | 'OR' | 'XOR'
    ;

vertex_id : STRING | INTEGER;
variable_name : IDENTIFIER;
label_name : IDENTIFIER;
property_name : IDENTIFIER;

constant
    : STRING
    | INTEGER
    | BOOLEAN
    | FLOAT
    ;

// Lexer Rules
MATCH : 'MATCH' ;
RETURN : 'RETURN' ;
WHERE : 'WHERE' ;
INSERT : 'INSERT' ;
VERTEX : 'VERTEX' ;
EDGE : 'EDGE' ;
VALUES : 'VALUES' ;
AS : 'AS' ;
AND : 'AND' ;
OR : 'OR' ;
XOR : 'XOR' ;
GO : 'GO' ;
FROM : 'FROM' ;
OVER : 'OVER' ;
STEPS : 'STEPS' ;
TO : 'TO' ;
REVERSELY : 'REVERSELY' ;
BIDIRECT : 'BIDIRECT' ;
YIELD : 'YIELD' ;

IDENTIFIER : [a-zA-Z_] [a-zA-Z0-9_]* ;

INTEGER : [0-9]+ ;
FLOAT : [0-9]+ '.' [0-9]+ ;
STRING : '"' (~['"])* '"' | '\'' (~[''])* '\'' ;
BOOLEAN : 'true' | 'false' ;

WS : [ \t\r\n]+ -> skip ;
