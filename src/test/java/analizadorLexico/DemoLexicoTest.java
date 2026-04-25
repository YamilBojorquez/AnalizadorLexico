package analizadorLexico;

import org.junit.Test;

import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertThrows;

public class DemoLexicoTest {
    @Test
    public void matchId() throws IOException {
        String testString = "id1";
        Reader stringReader = new StringReader(testString);
        DemoLexico lexico = new DemoLexico(stringReader);
        Token token = lexico.yylex();
        assertEquals(TokenConstant.ID, token.getTokenType());
    }

    @Test
    public void matchNum() throws IOException {
        String testString = "31458";
        Reader stringReader = new StringReader(testString);
        DemoLexico lexico = new DemoLexico(stringReader);
        Token token = lexico.yylex();
        assertEquals(TokenConstant.NUM, token.getTokenType());
    }

    @Test
    public void noMatch() throws IOException {
        String testString = "@";

        Exception exception = assertThrows(IOException.class, () -> {
            Reader stringReader = new StringReader(testString);
            DemoLexico lexico = new DemoLexico(stringReader);
            Token token = lexico.yylex();
        });
    }
}
