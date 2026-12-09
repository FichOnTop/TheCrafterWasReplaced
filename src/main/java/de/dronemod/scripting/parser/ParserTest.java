
package de.dronemod.scripting.parser;

import de.dronemod.scripting.lexer.Lexer;
import de.dronemod.scripting.lexer.Token;
import de.dronemod.scripting.parser.ast.*;
import org.apache.commons.compress.harmony.pack200.NewAttributeBands;

import java.util.List;

public class ParserTest {

    public static void main(String[] args) {
        String source = """
                a = True and False
                b = True or False
                c = True or False and False
                d = (True or False) and False
                e = 5 > 3 and 10 < 20
                f = not True or False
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
        else if (statement instanceof ExpressionStatement expressionStatement) {
            System.out.println(indentation + "ExpressionStatement");
            printExpression(expressionStatement.getExpression(), indent + 2);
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
