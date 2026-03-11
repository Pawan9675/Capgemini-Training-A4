package JavaCollections;

import java.util.*;

public class Day3c {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a decimal number: ");
        int decimal = sc.nextInt();

        Stack<Integer> stack = new Stack<>();
        int num = decimal;

        while (num > 0) {
            stack.push(num % 2);
            num = num / 2;
        }

        System.out.print("Decimal: " + decimal + "\nBinary: ");
        while (!stack.isEmpty()) {
            System.out.print(stack.pop());
        }
    }
}
