package de.dronemod.scripting.parser.ast;

import java.util.Objects;

public class AssignmentStatement extends Statement {

    private final String name;
    private final Expression value;

    public AssignmentStatement(String name, Expression value) {
        this.name = Objects.requireNonNull(name);
        this.value = Objects.requireNonNull(value);
    }

    public String getName() {
        return name;
    }

    public Expression getValue() {
        return value;
    }

}
