package analizadorLexico;

public class Token {
    private TokenConstant tokenType;
    private String lexeme;
    private int line;

    public Token(TokenConstant tokenType, String lexeme, int line, int column) {
        this.tokenType = tokenType;
        this.lexeme = lexeme;
        this.line = line + 1; // Para que la línea 0 sea la 1 para el usuario
    }

    public TokenConstant getTokenType() {
        return tokenType;
    }
    public void setTokenType(TokenConstant tokenType) {
        this.tokenType = tokenType;
    }
    public String getLexeme() {
        return lexeme;
    }
    public void setLexeme(String lexeme) {
        this.lexeme = lexeme;
    }
    public int getLine() {
        return line;
    }
    public void setLine(int line) {
        this.line = line;
    }

    @java.lang.Override
    public java.lang.String toString() {
        return "Token{" +
                "tokenType=" + tokenType +
                ", lexeme='" + lexeme + '\'' +
                ", line=" + line +
                '}';
    }
}
