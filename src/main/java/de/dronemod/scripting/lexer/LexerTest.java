
package de.dronemod.scripting.lexer;

import java.util.List;

public class LexerTest {

    public static void main(String[] args) {
        String source = """
                name = "Drone"
                message = "Hello
                World"
            """;

        try {
            Lexer lexer = new Lexer(source);
            List<Token> tokens = lexer.tokenize();

            for (Token token : tokens) {
                System.out.println(
                        "Line " + token.getLine() +
                                ", Column " + token.getColumn() +
                                ": " + token.getType() +
                                " -> " + token.getValue()
                );
            }
        }
        catch (LexerException e) {
            System.out.println(
                    "Lexer Error at line " + e.getLine() +
                            ", column " + e.getColumn() +
                            ": " + e.getMessage()
            );
        }
    }
}
