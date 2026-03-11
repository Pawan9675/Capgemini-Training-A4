package JavaCollections.Assignment;

import java.util.*;

public class SimpleDecoder {
    public static String decode(String s) {
        Stack<Integer> numStack = new Stack<>();
        Stack<String> strStack = new Stack<>();
        String current = "";
        int num = 0;

        for (char c : s.toCharArray()) {
            if (Character.isDigit(c)) {
                num = num * 10 + (c - '0');
            } else if (c == '[') {
                numStack.push(num);
                strStack.push(current);
                current = "";
                num = 0;
            } else if (c == ']') {
                int repeat = numStack.pop();
                String prev = strStack.pop();
                current = prev + current.repeat(repeat);
            } else {
                current += c;
            }
        }
        return current;
    }

    public static void main(String[] args) {
        String input = "3[a2[b]]";
        System.out.println(input + " → " + decode(input));
    }
}
