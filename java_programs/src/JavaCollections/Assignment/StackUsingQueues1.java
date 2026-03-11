package JavaCollections.Assignment;

import java.util.*;

class StackUsingQueues1 {
    Queue<Integer> q1 = new LinkedList<>();
    Queue<Integer> q2 = new LinkedList<>();

    void push(int x) {
        while (!q1.isEmpty()) q2.add(q1.remove());
        q1.add(x);
        while (!q2.isEmpty()) q1.add(q2.remove());
    }

    int pop() {
        if (q1.isEmpty()) return -1;
        return q1.remove();
    }
}
