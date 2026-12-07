package de.dronemod.scripting.lexer;

public enum TokenType {
    //values and names
    INTEGER,
    FLOAT,
    STRING,
    IDENTIFIER,

    //math operators
    PLUS,
    MINUS,
    MULTIPLY,
    DIVIDE,
    MODULO,
    POWER,

    //comparison operators
    EQUALS,
    NOT_EQUALS,
    GREATER,
    LESS,
    GREATER_EQUAL,
    LESS_EQUAL,
    ASSIGN,

    //other operands
    PLUS_ASSIGN,
    MINUS_ASSIGN,
    MULTIPLY_ASSIGN,
    DIVIDE_ASSIGN,
    AND,
    OR,
    NOT,

    //parentheses and punctuation marks
    LEFT_PAREN,
    RIGHT_PAREN,
    COLON,
    COMMA,
    DOT,

    //keywords
    IF,
    ELSE,
    FOR,
    WHILE,
    IN,
    BREAK,
    CONTINUE,
    TRUE,
    FALSE,

    //structure
    NEWLINE,
    INDENT,
    DEDENT,
    EOF
}
