package JavaCollections.Assignment;

import java.util.*;

public class RemoveInvalidParentheses {
    public static String removeInvalid(String s) {
        Stack<Integer> stack = new Stack<>();
        Set<Integer> invalid = new HashSet<>();

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c == '(') {
                stack.push(i);
            } else if (c == ')') {
                if (!stack.isEmpty()) {
                    stack.pop();
                } else {
                    invalid.add(i);
                }
            }
        }

        while (!stack.isEmpty()) {
            invalid.add(stack.pop());
        }

        StringBuilder result = new StringBuilder();
        for (int i = 0; i < s.length(); i++) {
            if (!invalid.contains(i)) {
                result.append(s.charAt(i));
            }
        }
        return result.toString();
    }

    public static void main(String[] args) {
        String input = "a)b(c)d";
        System.out.println("Input: " + input);
        System.out.println("Output: " + removeInvalid(input)); // ab(c)d
    }
}
