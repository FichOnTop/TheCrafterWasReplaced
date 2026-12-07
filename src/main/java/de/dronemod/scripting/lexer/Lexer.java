package de.dronemod.scripting.lexer;

import java.util.*;

public class Lexer {
    private String source;
    private int position;
    private char currentChar;
    private boolean atLineStart = true;

    private Stack<Integer> indentStack = new Stack<>();
    private List<Token> tokens = new ArrayList<>();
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
        this.source = Objects.requireNonNull(source.replace("\r\n", "\n"));
        position = 0;
        if (this.source.isEmpty()) {
            currentChar = '\0';
        }
        else {
            currentChar = this.source.charAt(position);
        }
        indentStack.push(0);
    }

    public List<Token> tokenize() {
        while (currentChar != '\0') {

            if (atLineStart) {
                handleIndentation();

                if (currentChar == '\0') {
                    break;
                }

                atLineStart = false;
            }

            if (Character.isDigit(currentChar)) {
                tokens.add(readNumber());
                continue;
            }

            if (Character.isLetter(currentChar) || currentChar == '_') {
                tokens.add(readIdentifier());
                continue;
            }

            if (currentChar == '"' || currentChar == '\'') {
                tokens.add(readString());
                continue;
            }

            switch (currentChar) {
                case '+':
                    tokens.add(readPlus());
                    break;

                case '-':
                    tokens.add(readMinus());
                    break;
                case '*':
                    tokens.add(readMultiply());
                    break;
                case '/':
                    tokens.add(readDivide());
                    break;
                case '%':
                    tokens.add(readModulo());
                    break;
                case '=':
                    tokens.add(readEquals());
                    break;
                case '!':
                    tokens.add(readNotEquals());
                    break;
                case '>':
                    tokens.add(readGreater());
                    break;
                case '<':
                    tokens.add(readLess());
                    break;
                case '(':
                    tokens.add(readLeftParen());
                    break;
                case ')':
                    tokens.add(readRightParen());
                    break;
                case ':':
                    tokens.add(readColon());
                    break;
                case ',':
                    tokens.add(readComma());
                    break;
                case '.':
                    tokens.add(readDot());
                    break;
                case ' ':
                case '\t':
                    advance();
                    break;

                case '\n':
                    tokens.add(readNewline());
                    break;

                case '#':
                    skipComment();
                    break;

                default:
                    throw new RuntimeException("Unexpected character: " + currentChar);
            }

        }

        while (indentStack.peek() > 0) {
            indentStack.pop();
            tokens.add(new Token(TokenType.DEDENT, ""));
        }

        tokens.add(new Token(TokenType.EOF, ""));
        return tokens;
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
        while (currentChar == ' ' || currentChar == '\t') {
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

    private char peek() {
        if (position + 1 < source.length()) {
            return source.charAt(position + 1);
        }

        return '\0';
    }

    private Token singleCharToken(TokenType type) {
        char value = currentChar;
        advance();
        return new Token(type, String.valueOf(value));
    }

    private Token readEquals() {
        if (peek() == '=') {
            advance();
            advance();
            return new Token(TokenType.EQUALS, "==");
        }
        else {
            return singleCharToken(TokenType.ASSIGN);
        }
    }

    private Token readNotEquals() {
        if (peek() == '=') {
            advance();
            advance();
            return new Token(TokenType.NOT_EQUALS, "!=");
        }
        else {
            throw new RuntimeException("Unexpected character '!'");
        }
    }

    private Token readGreater() {
        if (peek() == '=') {
            advance();
            advance();
            return new Token(TokenType.GREATER_EQUAL, ">=");
        }
        else {
            return singleCharToken(TokenType.GREATER);
        }
    }

    private Token readLess() {
        if (peek() == '=') {
            advance();
            advance();
            return new Token(TokenType.LESS_EQUAL, "<=");
        }
        else {
            return singleCharToken(TokenType.LESS);
        }
    }

    private Token readMultiply() {
        if (peek() == '*') {
            advance();
            advance();
            return new Token(TokenType.POWER, "**");
        }
        else if (peek() == '=') {
            advance();
            advance();
            return new Token(TokenType.MULTIPLY_ASSIGN, "*=");
        }
        else {
            return singleCharToken(TokenType.MULTIPLY);
        }
    }

    private Token readDivide() {
        if (peek() == '/') {
            throw new RuntimeException("Floor division '//' is not supported");
        }
        else if (peek() == '=') {
            advance();
            advance();
            return new Token(TokenType.DIVIDE_ASSIGN, "/=");
        }
        else {
            return singleCharToken(TokenType.DIVIDE);
        }
    }

    private Token readPlus() {
        if (peek() == '=') {
            advance();
            advance();
            return new Token(TokenType.PLUS_ASSIGN, "+=");
        }
        else {
            return singleCharToken(TokenType.PLUS);
        }
    }

    private Token readMinus() {
        if (peek() == '=') {
            advance();
            advance();
            return new Token(TokenType.MINUS_ASSIGN, "-=");
        }
        else {
            return singleCharToken(TokenType.MINUS);
        }
    }

    private Token readModulo() {
        return singleCharToken(TokenType.MODULO);
    }

    private Token readLeftParen() {
        return singleCharToken(TokenType.LEFT_PAREN);
    }

    private Token readRightParen() {
        return singleCharToken(TokenType.RIGHT_PAREN);
    }

    private Token readColon() {
        return singleCharToken(TokenType.COLON);
    }

    private Token readComma() {
        return singleCharToken(TokenType.COMMA);
    }

    private Token readDot() {
        return singleCharToken(TokenType.DOT);
    }

    private void skipComment() {
        while (currentChar != '\0' && currentChar != '\n') {
            advance();
        }
    }

    private Token readNewline() {
        atLineStart = true;
        return singleCharToken(TokenType.NEWLINE);
    }

    private void handleIndentation() {
        int currentIndentation = indentStack.peek();
        int indentation = 0;

        while (currentChar == ' ') {
            indentation++;
            advance();
        }

        if (currentChar == '\t') {
            throw new RuntimeException("Tabs are not allowed for indentation");
        }

        if (currentChar == '\n' || currentChar == '\0' || currentChar == '#') {
            return;
        }

        if (indentation % 4 != 0) {
            throw new RuntimeException("Invalid indentation");
        }

        if (indentation > currentIndentation) {
            indentStack.push(indentation);
            tokens.add(new Token(TokenType.INDENT, ""));
        }
        else if (indentation < currentIndentation) {
            while (indentation < indentStack.peek()) {
                indentStack.pop();
                tokens.add(new Token(TokenType.DEDENT, ""));
            }
        }

        if (indentation != indentStack.peek()) {
            throw new RuntimeException("Invalid indentation");
        }

    }
}
