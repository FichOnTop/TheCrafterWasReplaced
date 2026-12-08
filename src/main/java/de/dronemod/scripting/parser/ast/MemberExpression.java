package de.dronemod.scripting.parser.ast;

import java.util.Objects;

public class MemberExpression extends Expression {

    private final Expression object;
    private final String member;

    public MemberExpression(Expression object, String member) {
        this.object = Objects.requireNonNull(object);
        this.member = Objects.requireNonNull(member);
    }

    public Expression getObject() {
        return object;
    }

    public String getMember() {
        return member;
    }

}
