package de.dronemod.scripting.lexer;

import java.util.HashMap;
import java.util.Map;

public class Lexer {
    private String source;
    private int position;
    private char currentChar;

    private static final Map<String, TokenType> KEYWORDS = new HashMap<>();

    static {
        KEYWORDS.put("if", TokenType.IF);
        KEYWORDS.put("else", TokenType.ELSE);
        KEYWORDS.put("for", TokenType.FOR);
        KEYWORDS.put("while", TokenType.WHILE);
        KEYWORDS.put("in", TokenType.IN);
        KEYWORDS.put("break", TokenType.BREAK);
        KEYWORDS.put("continue", TokenType.CONTINUE);
        KEYWORDS.put("True", TokenType.TRUE);
        KEYWORDS.put("False", TokenType.FALSE);
        KEYWORDS.put("and", TokenType.AND);
        KEYWORDS.put("or", TokenType.OR);
        KEYWORDS.put("not", TokenType.NOT);
    }

    public Lexer(String source) {
        this.source = source;
        position = 0;
        if (source.isEmpty()) {
            currentChar = '\0';
        }
        else {
            currentChar = source.charAt(position);
        }
    }

    private void advance() {
        position += 1;
        if (position < source.length()) {
            currentChar = source.charAt(position);
        }
        else {
            currentChar = '\0';
        }
    }

    private void skipWhitespace() {
        while (Character.isWhitespace(currentChar)) {
            advance();
        }
    }

    private Token readIdentifier() {
        StringBuilder builder = new StringBuilder();

        while (Character.isLetter(currentChar) || currentChar == '_' || Character.isDigit(currentChar)) {
            builder.append(currentChar);
            advance();
        }

        String tokenString = builder.toString();
        TokenType type = KEYWORDS.get(tokenString);

        if (type == null) {
            type = TokenType.IDENTIFIER;
        }

        return new Token(type, tokenString);
    }

    private Token readNumber() {
        TokenType type = TokenType.INTEGER;
        StringBuilder builder = new StringBuilder();

        while (Character.isDigit(currentChar)) {
            builder.append(currentChar);
            advance();
        }

        if (currentChar == '.') {
            type = TokenType.FLOAT;
            builder.append(currentChar);
            advance();

            if (!Character.isDigit(currentChar)) {
                throw new RuntimeException("Invalid number");
            }

            while (Character.isDigit(currentChar)) {
                builder.append(currentChar);
                advance();
            }

            if (currentChar == '.') {
                throw new RuntimeException("Invalid number");
            }
        }

        return new Token(type, builder.toString());
    }

    private Token readString() {
        StringBuilder builder = new StringBuilder();
        char quote = currentChar;

        advance();

        while (currentChar != quote && currentChar != '\0') {
            builder.append(currentChar);
            advance();
        }

        if (currentChar != quote) {
            throw new RuntimeException("Unterminated string");
        }

        advance();

        return new Token(TokenType.STRING, builder.toString());
    }
}
