
package de.dronemod.scripting.parser;

import de.dronemod.scripting.lexer.Lexer;
import de.dronemod.scripting.lexer.Token;
import de.dronemod.scripting.parser.ast.*;

import java.util.List;

public class ParserTest {

    public static void main(String[] args) {
        String source = """
                print(not 5 > 3)
                print(not True and False)
                print(5 > 3 and 10 < 20)
                print(not (5 > 3))
                
                print(-5)
                print(-2 * 3)
                print(-2 ** 2)
                print((-2) ** 2)
                print(2 ** -2)
                    """;

        try {
            Lexer lexer = new Lexer(source);
            List<Token> tokens = lexer.tokenize();

            Parser parser = new Parser(tokens);
            List<Statement> statements = parser.parse();

            System.out.println("Parsed statements: " + statements.size());

            for (Statement statement : statements) {
                printStatement(statement, 0);
            }

        } catch (RuntimeException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }


    private static void printStatement(Statement statement, int indent) {
        String indentation = " ".repeat(indent);

        if (statement instanceof AssignmentStatement assignment) {
            System.out.println(indentation + "AssignmentStatement (" + assignment.getName() + ")");
            printExpression(assignment.getValue(), indent + 2);
        }
        else if (statement instanceof CompoundAssignmentStatement compound) {
            System.out.println(indentation + "CompoundAssignmentStatement (" + compound.getName() + ")");
            System.out.println(indentation + "  Operator: " + compound.getOperator());
            printExpression(compound.getValue(), indent + 2);
        }
        else if (statement instanceof ExpressionStatement expressionStatement) {
            System.out.println(indentation + "ExpressionStatement");
            printExpression(expressionStatement.getExpression(), indent + 2);
        }
        else if (statement instanceof IfStatement ifStatement) {
            System.out.println(indentation + "IfStatement");

            System.out.println(indentation + "  Condition:");
            printExpression(ifStatement.getCondition(), indent + 4);

            System.out.println(indentation + "  ThenBlock:");
            for (Statement s : ifStatement.getThenBlock().getStatements()) {
                printStatement(s, indent + 4);
            }

            if (ifStatement.getElseBlock() != null) {
                System.out.println(indentation + "  ElseBlock:");
                for (Statement s : ifStatement.getElseBlock().getStatements()) {
                    printStatement(s, indent + 4);
                }
            }
        }
        else if (statement instanceof ForStatement forStatement) {
            System.out.println(indentation + "ForStatement");

            System.out.println(indentation + "  Variable:");
            printExpression(forStatement.getVariable(), indent + 4);

            System.out.println(indentation + "  Iterable:");
            printExpression(forStatement.getIterable(), indent + 4);

            System.out.println(indentation + "  Body:");
            for (Statement s : forStatement.getBody().getStatements()) {
                printStatement(s, indent + 4);
            }
        }
        else if (statement instanceof WhileStatement whileStatement) {
            System.out.println(indentation + "WhileStatement");

            System.out.println(indentation + "  Condition:");
            printExpression(whileStatement.getCondition(), indent + 4);

            System.out.println(indentation + "  Body:");
            for (Statement s : whileStatement.getBody().getStatements()) {
                printStatement(s, indent + 4);
            }
        }
        else if(statement instanceof BreakStatement breakStatement) {
            System.out.println(indentation + "BreakStatement");
        }
        else if(statement instanceof ContinueStatement continueStatement) {
            System.out.println(indentation + "ContinueStatement");
        }
    }

    private static void printExpression(Expression expression, int indent) {
        String indentation = " ".repeat(indent);

        if (expression instanceof LiteralExpression literal) {
            System.out.println(indentation + "LiteralExpression (" + literal.getValue() + ")");
        }
        else if (expression instanceof BinaryExpression binary) {
            System.out.println(indentation + binary.getOperator());
            printExpression(binary.getLeft(), indent + 2);
            printExpression(binary.getRight(), indent + 2);
        }
        else if (expression instanceof VariableExpression variable) {
            System.out.println(indentation + "VariableExpression (" + variable.getName() + ")");
        }
        else if (expression instanceof CallExpression call) {
            System.out.println(indentation + "CallExpression");
            printExpression(call.getCallee(), indent + 2);

            for (Expression argument : call.getArguments()) {
                printExpression(argument, indent + 2);
            }
        }
        else if (expression instanceof MemberExpression member) {
            System.out.println(indentation + "MemberExpression (" + member.getMember() + ")");

            printExpression(member.getObject(), indent + 2);
        }
        else if (expression instanceof UnaryExpression unary) {
            System.out.println(indentation + "UnaryExpression (" + unary.getOperator() + ")");

            printExpression(unary.getOperand(), indent + 2);
        }
    }

}
