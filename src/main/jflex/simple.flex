package analizadorLexico;

%%
%public
%class DemoLexico
%type Token
%line
%column

digit = [0-9]
letter = [a-zA-Z]
whitespace = [ \t\r\n]

%eofval{
    return new Token(TokenConstant.EOF, "EOF", yyline, yycolumn);
%eofval}

%%

/* Palabras Reservadas J-Custom */
"class" | "start" | "main"  { return new Token(TokenConstant.PR_STRUCT, yytext(), yyline, yycolumn); }
"if" | "else" | "while"     { return new Token(TokenConstant.PR_CONTROL, yytext(), yyline, yycolumn); }
"show"                      { return new Token(TokenConstant.PRINT, yytext(), yyline, yycolumn); }

/* Tipos de Datos */
"int" | "double" | "boolean" | "String" | "float" { return new Token(TokenConstant.PR_DATATYPE, yytext(), yyline, yycolumn); }

/* Booleanos */
"true" | "false"     { return new Token(TokenConstant.LITERAL_BOOL, yytext(), yyline, yycolumn); }

/* Operadores Relacionales y Lógicos */
"==" | "!=" | "<" | ">" | "<=" | ">=" { return new Token(TokenConstant.OP_REL, yytext(), yyline, yycolumn); }
"&&" | "||"                           { return new Token(TokenConstant.OP_LOG, yytext(), yyline, yycolumn); }
"+" | "-" | "*" | "/"                 { return new Token(TokenConstant.OP_ARIT, yytext(), yyline, yycolumn); }
"="                                   { return new Token(TokenConstant.ASSIGN, yytext(), yyline, yycolumn); }
/* Símbolos */
"(" | ")" | "{" | "}" | ";" { return new Token(TokenConstant.SYM_STRUCT, yytext(), yyline, yycolumn); }

/* Identificadores */
{letter}({letter}|{digit})* { return new Token(TokenConstant.ID, yytext(), yyline, yycolumn); }

/* Números (Enteros y Decimales para Double) */
{digit}+ ("." {digit}+)?    { return new Token(TokenConstant.NUM, yytext(), yyline, yycolumn); }

/* Cadenas (String Literals) */
\" [^\"]* \"                { return new Token(TokenConstant.STRING_LITERAL, yytext(), yyline, yycolumn); }

/* Ignorar espacios */
{whitespace}+ { /* ignore */ }

/* Error Léxico */
[^] { return new Token(TokenConstant.ERROR, yytext(), yyline, yycolumn); }