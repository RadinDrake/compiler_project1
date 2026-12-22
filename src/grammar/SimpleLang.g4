/*
 * STUDENT STARTER -- SimpleLang, syntax only.
 * Complete all 8 numbered tasks in the project statement.
 * Read Statement/simplelang-doc.md and Statement/project-statement.md.
 * Preserve the grammar name, program entry point and the base rule/token names.
 * Add helper rules and tokens as needed. Never edit generated Java files.
 */
grammar SimpleLang;

// TODO 07: Support typed function definitions BEFORE main, optional typed
// parameters, call arguments, calls as expressions/statements, and return.
// The original funcCall below is intentionally unreachable from program.
program : main EOF;
main : MAIN LPAR RPAR LBRACE stmt* RBRACE;

// TODO 01: Add a reusable block statement (including empty/nested blocks).
// TODO 05: Add while (expr) stmt, allowing simple and block bodies.
stmt
    : assign
    | ifStmt
    | printStmt
    | varDec
    ;

// TODO 02: Allow an optional, nonempty initializer in declarations.
// TODO 03: Add Sophia-style function pointer types, including void and nested signatures.
// TODO 06: Add bounded arrays of any rank, nonempty literals at every nesting level, and reads/writes with consecutive indices.
// Keep void restricted to function results when implementing task 07.
type : INT | BOOL | STRING;
varDec : type ID SEMI;
printStmt : PRINT LPAR expr RPAR SEMI;
assign : ID ASSIGN expr SEMI;
ifStmt : IF LPAR expr RPAR stmt (ELSE stmt)?;

// TODO 08: Add lambda(typed parameters) => expr and calls of parenthesized lambdas.
// TODO 04: Support / and % at multiplication precedence, grouping, unary + - !, comparisons,
// equality, && and ||. Follow the full precedence table in the language doc.
expr
    : primaryExpr
    | expr MULT expr
    | expr (PLUS | MINUS) expr
    ;

funcCall : ID LPAR RPAR;
primaryExpr : ID | INT_VAL | TRUE | FALSE | STRING_VAL;

// Base keywords. Add new reserved words BEFORE ID.
MAIN : 'main';
IF : 'if';
ELSE : 'else';
INT : 'int';
BOOL : 'bool';
STRING : 'string';
TRUE : 'true';
FALSE : 'false';
PRINT : 'print';

LBRACE : '{';
RBRACE : '}';
SEMI : ';';
ASSIGN : '=';
PLUS : '+';
MINUS : '-';
MULT : '*';
DIV : '/';
LPAR : '(';
RPAR : ')';

ID : [a-zA-Z_][a-zA-Z0-9_]*;
STRING_VAL : '"' ( '\\' ["\\nrt] | ~["\\\r\n] )* '"';
INT_VAL : '0' | [1-9][0-9]*;

WHITE_SPACE : [ \t\r\n]+ -> skip;
LINE_COMMENT : '//' ~[\r\n]* -> skip;
BLOCK_COMMENT : '/*' .*? '*/' -> skip;
