package JavaCollections.Assignment;

import java.util.*;

public class Celebrity {
    static int[][] M = {
        {0,1,1,0},
        {0,0,1,0},
        {0,0,0,0},
        {0,1,1,0}
    };

    static boolean knows(int a, int b) {
        return M[a][b] == 1;
    }

    static int findCelebrity(int n) {
        Stack<Integer> stack = new Stack<>();
        for (int i = 0; i < n; i++) stack.push(i);

        while (stack.size() > 1) {
            int a = stack.pop();
            int b = stack.pop();
            if (knows(a, b)) stack.push(b);
            else stack.push(a);
        }

        int candidate = stack.pop();


        for (int i = 0; i < n; i++) {
            if (i != candidate) {
                if (knows(candidate, i) || !knows(i, candidate)) {
                    return -1;
                }
            }
        }
        return candidate;
    }

    public static void main(String[] args) {
        int n = 4;
        int celeb = findCelebrity(n);
        if (celeb == -1) System.out.println("No celebrity found");
        else System.out.println("Celebrity is person " + celeb);
    }
}
