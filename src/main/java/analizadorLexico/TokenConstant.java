package analizadorLexico;

public enum TokenConstant {
    PR_STRUCT, PR_CONTROL, PRINT, PR_DATATYPE,
    LITERAL_BOOL, OP_REL, OP_LOG, OP_ARIT,
    ASSIGN, SYM_STRUCT, ID, NUM,
    STRING_LITERAL, ERROR, EOF
}