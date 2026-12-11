package de.dronemod.scripting.runtime;

import de.dronemod.scripting.parser.ast.*;
import de.dronemod.scripting.lexer.TokenType;

import java.util.List;
import java.util.Map;
import java.util.Objects;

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
        if (statement instanceof AssignmentStatement assignmentStatement) {
            Object value = evaluate(assignmentStatement.getValue());

            if (environment.contains(assignmentStatement.getName())) {
                environment.assign(assignmentStatement.getName(), value);
            }
            else {
                environment.define(assignmentStatement.getName(), value);
            }
        }
        else if (statement instanceof BlockStatement blockStatement) {
            for (Statement innerStatement : blockStatement.getStatements()) {
                execute(innerStatement);
            }
        }
        else if (statement instanceof IfStatement ifStatement) {
            Object condition = evaluate(ifStatement.getCondition());
            if (!(condition instanceof Boolean)) {
                throw new RuntimeException("If condition must be a boolean");
            }
            if ((Boolean) condition) {
                execute(ifStatement.getThenBlock());
            }
            else if (ifStatement.getElseBlock() != null) {
                execute(ifStatement.getElseBlock());
            }
        }
        else if (statement instanceof WhileStatement whileStatement) {
            while (true) {
                Object condition = evaluate(whileStatement.getCondition());
                if (!(condition instanceof Boolean)) {
                    throw new RuntimeException("While condition must be a boolean");
                }
                if (!(Boolean) condition) {
                    break;
                }
                execute(whileStatement.getBody());
            }
        }
    }

    private Object evaluate(Expression expression) {
        if (expression instanceof LiteralExpression literalExpression) {
            return literalExpression.getValue();
        }
        else if (expression instanceof VariableExpression variableExpression) {
            return environment.get(variableExpression.getName());
        }
        else if (expression instanceof BinaryExpression binaryExpression) {
            Object left = evaluate(binaryExpression.getLeft());

            if (binaryExpression.getOperator() == TokenType.AND
                    && Boolean.FALSE.equals(left)) {
                return false;
            }

            if (binaryExpression.getOperator() == TokenType.OR
                    && Boolean.TRUE.equals(left)) {
                return true;
            }

            Object right = evaluate(binaryExpression.getRight());
            boolean bothIntegers = left instanceof Integer && right instanceof Integer;
            switch (binaryExpression.getOperator()) {
                case PLUS:
                    if (left instanceof String && right instanceof String) {
                        return (String) left + (String) right;
                    }
                    checkNumberOperands(left, right);
                    if (bothIntegers) {
                        return ((Integer) left) + ((Integer) right);
                    }
                    return ((Number) left).doubleValue() + ((Number) right).doubleValue();
                case MINUS:
                    checkNumberOperands(left, right);
                    if (bothIntegers) {
                        return ((Integer) left) - ((Integer) right);
                    }
                    return ((Number) left).doubleValue() - ((Number) right).doubleValue();
                case MULTIPLY:
                    checkNumberOperands(left, right);
                    if (bothIntegers) {
                        return ((Integer) left) * ((Integer) right);
                    }
                    return ((Number) left).doubleValue() * ((Number) right).doubleValue();
                case DIVIDE:
                    checkNumberOperands(left, right);
                    if (((Number) right).doubleValue() == 0.0) {
                        throw new RuntimeException("Division by zero");
                    }
                    return ((Number) left).doubleValue() / ((Number) right).doubleValue();
                case MODULO:
                    checkNumberOperands(left, right);
                    if (((Number) right).doubleValue() == 0.0) {
                        throw new RuntimeException("Division by zero");
                    }
                    if (bothIntegers) {
                        return ((Integer) left) % ((Integer) right);
                    }
                    return ((Number) left).doubleValue() % ((Number) right).doubleValue();
                case POWER:
                    checkNumberOperands(left, right);
                    double result = Math.pow(
                            ((Number) left).doubleValue(),
                            ((Number) right).doubleValue()
                    );

                    if (bothIntegers && result == Math.floor(result)) {
                        return (int) result;
                    }

                    return result;
                case EQUALS:
                    return Objects.equals(left, right);
                case NOT_EQUALS:
                    return !Objects.equals(left, right);
                case GREATER:
                    checkNumberOperands(left, right);
                    return ((Number) left).doubleValue() > ((Number) right).doubleValue();
                case LESS:
                    checkNumberOperands(left, right);
                    return ((Number) left).doubleValue() < ((Number) right).doubleValue();

                case GREATER_EQUAL:
                    checkNumberOperands(left, right);
                    return ((Number) left).doubleValue() >= ((Number) right).doubleValue();

                case LESS_EQUAL:
                    checkNumberOperands(left, right);
                    return ((Number) left).doubleValue() <= ((Number) right).doubleValue();
                case AND:
                    checkBooleanOperands(left, right);
                    return (boolean) left && (boolean) right;
                case OR:
                    checkBooleanOperands(left, right);
                    return (boolean) left || (boolean) right;
                default:
                    throw new RuntimeException("Unsupported binary operator");
            }
        }
        else if (expression instanceof UnaryExpression unaryExpression) {
            Object operand = evaluate(unaryExpression.getOperand());

            switch (unaryExpression.getOperator()) {
                case MINUS:
                    if (operand instanceof Integer) {
                        return -(Integer) operand;
                    }
                    if (operand instanceof Double) {
                        return -((Double) operand);
                    }
                    throw new RuntimeException("Operand must be a number");

                case NOT:
                    if (operand instanceof Boolean) {
                        return !(Boolean) operand;
                    }
                    throw new RuntimeException("Operand must be a boolean");

                default:
                    throw new RuntimeException("Unsupported unary operator");
            }
        }
        throw new RuntimeException("Unsupported expression");
    }

    private void checkNumberOperands(Object left, Object right) {
        if (!(left instanceof Number) || !(right instanceof Number)) {
            throw new RuntimeException("Operands must be numbers");
        }
    }

    private void checkBooleanOperands(Object left, Object right) {
        if (!(left instanceof Boolean) || !(right instanceof Boolean)) {
            throw new RuntimeException("Operands must be booleans");
        }
    }

    public Object getVariable(String name) {
        return environment.get(name);
    }

    public Map<String, Object> getVariables() {
        return environment.getVariables();
    }

}