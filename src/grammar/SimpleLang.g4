/*
 * STUDENT STARTER -- SimpleLang, syntax only.
 * Complete all 8 numbered tasks in the project statement.
 * Read Statement/simplelang-doc.md and Statement/project-statement.md.
 * Preserve the grammar name, program entry point and the base rule/token names.
 * Add helper rules and tokens as needed. Never edit generated Java files.
 */
grammar SimpleLang;


// parameters, call arguments, calls as expressions/statements, and return.
// The original funcCall below is intentionally unreachable from program.
program : function* main EOF;

main : MAIN LPAR RPAR LBRACE stmt* RBRACE;

function : (type | VOID) ID LPAR ((func | type) ID (SEMICOLON (type | func) ID)*)* RPAR LBRACE stmt* (RETURN expr* SEMI)* RBRACE;

stmt
    : assign
    | ifStmt
    | printStmt
    | varDec
    | expr SEMI
    | WHILE LPAR expr RPAR stmt*
    | funcCall SEMI
    | func (ID | array) ((ASSIGN (ID | expr | funcCall) SEMI) | SEMI)
    | ID LPAR (ID | INT)* RPAR SEMI
    | INT array
    | LBRACE stmt* RBRACE
    | RETURN (expr | funcCall)* SEMI
    ;


// TODO 03: Add Sophia-style function pointer types, including void and nested signatures.
// TODO 06: Add bounded arrays of any rank, nonempty literals at every nesting level, and reads/writes with consecutive indices.
// Keep void restricted to function results when implementing task 07.
type : INT | BOOL | STRING;
varDec : (type ID SEMI) | (type ID ASSIGN(INT_VAL | expr | funcCall)SEMI) | (type ID (SOMETHINGLEFT (((MINUS | PLUS)* INT_VAL)|) WAITING ((MINUS | PLUS)* INT_VAL) SOMETHINGRIGHT)* (ASSIGN expr)* SEMI);
printStmt : PRINT LPAR expr RPAR SEMI;
assign : ID (SOMETHINGLEFT (ID | INT_VAL | expr)* SOMETHINGRIGHT)* ASSIGN (expr | funcCall)* SEMI;
ifStmt : IF LPAR expr RPAR stmt (ELSE stmt)?;
func : FUNC BIGGER ((VOID | ((func | INT) (INTPRIME)*) | func)POINTING(VOID | INT | func)) SMALLER;
array : ID SOMETHINGLEFT (MINUS)*INT_VAL WAITING (MINUS)*INT_VAL SOMETHINGRIGHT ((ASSIGN SOMETHINGLEFT arrayInArray SOMETHINGRIGHT SEMI) | SEMI);
arrayInArray : (SOMETHINGLEFT arrayInArray SOMETHINGRIGHT) | (((INT_VAL|expr) (SEMICOLON (INT_VAL|expr))*)) | ((expr) (SEMICOLON expr)*);
// while : WHILE LPAR expr RPAR ((LBRACE stmt* RBRACE) | stmt);

// equality, && and ||. Follow the full precedence table in the language doc.
expr
    : primaryExpr
    | LPAR expr RPAR
    | (PLUS | MINUS | NOT)  expr
    | expr (MULT | DIV | REMAINDER) expr
    | expr (PLUS | MINUS) expr
    | expr (BIGGER | BIGGEROREQUAL | SMALLER | SMALLOREQUAL) expr
    | expr (MAYBEEQUAL | MAYBENOTEQUAL) expr
    | expr ATFMANTEGHI expr
    | expr FASLMANTEGHI expr
    |ID (SOMETHINGLEFT expr SOMETHINGRIGHT)*
    | SOMETHINGLEFT expr (SEMICOLON expr)* SOMETHINGRIGHT
    | ID SOMETHINGLEFT INT_VAL SOMETHINGRIGHT
    | ID LPAR ((ID | INT_VAL) (SEMICOLON (ID | INT_VAL))* ) RPAR
    | ID SOMETHINGLEFT INT_VAL SOMETHINGRIGHT LPAR ID (SEMICOLON ID)* RPAR
    | LPAR* LAMBDA LPAR (type ID (SEMICOLON type ID)*)* RPAR POINTING1 (expr | funcCall)* RPAR* (LPAR ((expr | funcCall) (SEMICOLON (expr | funcCall))*)* RPAR)*
    ;

funcCall : ID LPAR ((expr | funcCall) (SEMICOLON (expr | funcCall))*)* RPAR;
primaryExpr : ID | INT_VAL | TRUE | FALSE | STRING_VAL;

// Base keywords. Add new reserved words BEFORE ID.
MAIN : 'main';
IF : 'if';
ELSE : 'else';
INT : 'int';
INTPRIME : ',int';
BOOL : 'bool';
STRING : 'string';
TRUE : 'true';
FALSE : 'false';
PRINT : 'print';
WHILE : 'while';
FUNC : 'func';
POINTING : '->';
VOID :'void';
RETURN : 'return';
LAMBDA : 'lambda';
WAITING : '..';

LBRACE : '{';
RBRACE : '}';
SOMETHINGLEFT : '[';
SOMETHINGRIGHT : ']';
SEMI : ';';
ASSIGN : '=';
PLUS : '+';
MINUS : '-';
NOT : '!';
MULT : '*';
DIV : '/';
LPAR : '(';
RPAR : ')';
BIGGER : '<';
SMALLER : '>';
BIGGEROREQUAL : '<=';
SMALLOREQUAL : '>=';
ATFMANTEGHI : '&&';
FASLMANTEGHI : '||';
MAYBEEQUAL : '==';
MAYBENOTEQUAL : '!=';
REMAINDER : '%';
SEMICOLON  : ',';
POINTING1 :'=>';

ID : [a-zA-Z_][a-zA-Z0-9_]*;
STRING_VAL : '"' ( '\\' ["\\nrt] | ~["\\\r\n] )* '"';
INT_VAL : '0' | [1-9][0-9]*;

WHITE_SPACE : [ \t\r\n]+ -> skip;
LINE_COMMENT : '//' ~[\r\n]* -> skip;
BLOCK_COMMENT : '/*' .*? '*/' -> skip;
