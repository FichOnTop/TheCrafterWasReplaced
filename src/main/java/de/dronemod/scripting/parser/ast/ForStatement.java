package de.dronemod.scripting.parser.ast;

import java.util.Objects;

public class ForStatement extends Statement {

    private final VariableExpression variable;
    private final Expression iterable;
    private final BlockStatement body;

    public ForStatement(VariableExpression variable, Expression iterable, BlockStatement body) {
        this.variable = Objects.requireNonNull(variable);
        this.iterable = Objects.requireNonNull(iterable);
        this.body = Objects.requireNonNull(body);
    }

    public VariableExpression getVariable() {
        return variable;
    }

    public Expression getIterable() {
        return iterable;
    }

    public BlockStatement getBody() {
        return body;
    }

}
