
package de.dronemod.scripting.lexer;

import java.util.List;

public class LexerTest {

    public static void main(String[] args) {

        String source = """
                message = "Hello World'
                """;

        Lexer lexer = new Lexer(source);
        List<Token> tokens = lexer.tokenize();

        for (Token token : tokens) {
            String value = token.getValue()
                    .replace("\n", "\\n");

            System.out.println(token.getType() + " -> " + value);
        }
    }
}
