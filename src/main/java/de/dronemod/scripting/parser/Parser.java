package de.dronemod.scripting.parser;

import de.dronemod.scripting.lexer.Token;

import java.util.List;
import java.util.Objects;

public class Parser {

    private final List<Token> tokens;
    private int position = 0;

    public Parser(List<Token> tokens) {
        this.tokens = List.copyOf(Objects.requireNonNull(tokens));
    }

}
