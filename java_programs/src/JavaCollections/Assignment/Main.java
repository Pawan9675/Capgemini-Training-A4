package JavaCollections.Assignment;

import java.util.*;

class MinMaxStack {
    Stack<Integer> stack = new Stack<>();
    int min, max;

    void push(int x) {
        if (stack.isEmpty()) {
            stack.push(x);
            min = x;
            max = x;
        } else {
            if (x < min) {
                stack.push(2 * x - min);
                min = x;
            } else if (x > max) {
                stack.push(2 * x - max);
                max = x;
            } else {
                stack.push(x);
            }
        }
    }

    int pop() {
        if (stack.isEmpty()) throw new EmptyStackException();
        int top = stack.pop();

        if (top < min) {
            int oldMin = min;
            min = 2 * min - top;
            return oldMin;
        } else if (top > max) {
            int oldMax = max;
            max = 2 * max - top;
            return oldMax;
        } else {
            return top;
        }
    }

    int getMin() {
        if (stack.isEmpty()) throw new EmptyStackException();
        return min;
    }

    int getMax() {
        if (stack.isEmpty()) throw new EmptyStackException();
        return max;
    }
}

public class Main {
    public static void main(String[] args) {
        MinMaxStack s = new MinMaxStack();
        s.push(10);
        s.push(5);
        s.push(20);

        System.out.println("Min: " + s.getMin());
        System.out.println("Max: " + s.getMax());

        System.out.println("Pop: " + s.pop());
        System.out.println("Min: " + s.getMin());
        System.out.println("Max: " + s.getMax());
    }
}
