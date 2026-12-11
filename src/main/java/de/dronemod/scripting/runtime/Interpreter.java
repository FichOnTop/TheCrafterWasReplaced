package de.dronemod.scripting.runtime;

import de.dronemod.scripting.parser.ast.Statement;

import java.util.List;

public class Interpreter {

    private final Environment environment;

    public Interpreter() {
        this.environment = new Environment();
    }

    public void interpret(List<Statement> statements) {
        for (Statement statement : statements) {
            execute(statement);
        }
    }

    private void execute(Statement statement) {

    }

}