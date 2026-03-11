package JavaCollections.Assignment;

import java.util.*;

class EasyExpressionEngine {
    static Stack<Integer> history = new Stack<>();

    static String toPostfix(String expr) {
        Stack<Character> stack = new Stack<>();
        StringBuilder postfix = new StringBuilder();

        for (char c : expr.toCharArray()) {
            if (Character.isDigit(c)) {
                postfix.append(c);
            } else if (c == '(') {
                stack.push(c);
            } else if (c == ')') {
                while (!stack.isEmpty() && stack.peek() != '(') {
                    postfix.append(stack.pop());
                }
                stack.pop();
            } else if (c == '+' || c == '-' || c == '*' || c == '/') {
                while (!stack.isEmpty() && precedence(stack.peek()) >= precedence(c)) {
                    postfix.append(stack.pop());
                }
                stack.push(c);
            }
        }
        while (!stack.isEmpty()) {
            postfix.append(stack.pop());
        }
        return postfix.toString();
    }

    // Evaluate postfix
    static int evalPostfix(String postfix) {
        Stack<Integer> stack = new Stack<>();
        for (char c : postfix.toCharArray()) {
            if (Character.isDigit(c)) {
                stack.push(c - '0');
            } else {
                int b = stack.pop();
                int a = stack.pop();
                stack.push(apply(a, b, c));
            }
        }
        int result = stack.pop();
        history.push(result);
        return result;
    }

    static Integer undo() {
        if (!history.isEmpty()) {
            history.pop();
            return history.isEmpty() ? null : history.peek();
        }
        return null;
    }

    // Helpers
    static int precedence(char op) {
        if (op == '+' || op == '-') return 1;
        if (op == '*' || op == '/') return 2;
        return 0;
    }

    static int apply(int a, int b, char op) {
        if (op == '+') return a + b;
        if (op == '-') return a - b;
        if (op == '*') return a * b;
        if (op == '/') return a / b;
        return 0;
    }

    public static void main(String[] args) {
        String expr = "(10+5)*2";
        String postfix = toPostfix(expr);
        int result = evalPostfix(postfix);
        System.out.println(expr + " = " + result);

        System.out.println("UNDO → " + undo());
    }
}
