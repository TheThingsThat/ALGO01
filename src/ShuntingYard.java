package com.src;
import java.util.*;

public class ShuntingYard {

    public static ArrayList<String> strList = new ArrayList<>();

    public String infixToPostfix(String infix) {
        // TODO: Implement the shunting yard algorithm
        // You'll need:
        // - A stack to hold operators temporarily
        // - An output queue or list for the result
        // - Logic to tokenize the input string
        // - Logic to handle operator precedence

        List<String> tokens = tokenize(infix);

        String result = "";
        Stack<String> stack = new Stack<>();

        // STACK & QUEUE SORTING
        for (String t : tokens) {
            if (isNumber(t)) {
                result += t + " ";
            } else if (t.equals("(")) {
                stack.push(t);
            } else if (t.equals(")")) {
                while (!stack.isEmpty() && !stack.peek().equals("(")) {
                    result += stack.pop() + " ";
                }
                if (stack.isEmpty()) {
                    throw new IllegalArgumentException("Parentheses mismatched");
                }
                stack.pop();
            } else if (isOperator(t)) {
                while (!stack.isEmpty()
                        && isOperator(stack.peek())
                        && !stack.peek().equals("(")
                        && ((getPrecedence(stack.peek()) > getPrecedence(t))
                        || (getPrecedence(stack.peek()) == getPrecedence(t)) && !(t.equals("^")))) {
                    result += stack.pop() + " ";
                }
                stack.push(t);
            } else {
                throw new IllegalArgumentException("Unknown symbol");
            }
        }

        while (!stack.isEmpty()) {
            String str = stack.pop();

            if (str.equals("(")) {
                throw new IllegalArgumentException("Parentheses mismatched");
            }

            result += str + " ";
        }

/*
        for (String oper : stack) {
            if (oper.equals("(") || oper.equals(")")) {
                throw new IllegalArgumentException("Parentheses mismatched");
            }
        }
 */

        return result;
    }
    public double evaluatePostfix(String postfix) {
        if (postfix == null || postfix.isEmpty()) {
            throw new IllegalArgumentException("Postfix empty");
        }

        Stack<Double> stack = new Stack<>();
        String[] tokens = postfix.trim().split("\\s+"); // ChatGPT recommended this but I have no idea how well it works

        for (String t : tokens) {
            if (isNumber(t)) {
                stack.psuh(Double.parseDouble(t));
            } else if (isOperator(t)) {
                if (stack.size() < 2) {
                    throw new IllegalArgumentException("Postfix invalid");
                }

                double b = stack.pop();
                double a = stack.pop();

                double res = switch(t) {
                    case "+" -> a + b;
                    case "-" -> a - b;
                    case "*" -> a * b;
                    case "/" -> a / b;
                    case "^" -> Math.pow(a, b);
                    default -> throw new IllegalArgumentException("Invalid operator");
                };

                stack.push(res);
            } else {
                throw new IllegalArgumentException("Non-operator/number symbol");
            }
        }

        if (stack.size != 1) {
            throw new IllegalArgumentException("Postfix invalid");
        }

        return stack.pop()
    }
    private int getPrecedence(String operator) {
        if (!isOperator(operator)) {
            throw new IllegalArgumentException("Invalid Operator");
        }

        return switch (operator) {
            case "^" -> 3;
            case "*","/"  -> 2;
            case "+", "-" -> 1;
            default -> 1;
        };
    }
    private boolean isOperator(String c) {
        return c.equals("+") || c.equals("-") || c.equals("*") || c.equals("/") || c.equals("^");
    }
    private boolean isNumber(String token) {
        if (token == null || token.isEmpty()) {
            throw new IllegalArgumentException("Token is empty");
        }

        try {
            Double.parseDouble(token);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }
    private static List<String> tokenize(String expression) {
        // ERROR CHECK
        if (expression == null || expression.isEmpty()) {
            throw new IllegalArgumentException("String is empty");
        }

        // MAIN METHOD
        for (int i = 0; i < expression.length(); i++) {
            int j = i;

            while (j < n && expression.charAt(j) != ' ') {
                j++;
            }

            strList.add(expression.substring(i, j));
            i = j;
        }

        return strList;
    }
}