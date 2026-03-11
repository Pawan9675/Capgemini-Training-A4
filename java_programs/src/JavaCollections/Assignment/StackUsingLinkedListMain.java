package JavaCollections.Assignment;

class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
        this.next = null;
    }
}

class MyQueue {
    Node front, rear;

    // enqueue
    void add(int x) {
        Node newNode = new Node(x);

        if (rear == null) {
            front = rear = newNode;
            return;
        }

        rear.next = newNode;
        rear = newNode;
    }

    // dequeue
    int remove() {
        if (front == null) {
            System.out.println("Queue Underflow");
            return -1;
        }

        int value = front.data;
        front = front.next;

        if (front == null)
            rear = null;

        return value;
    }

    // peek
    int peek() {
        if (front == null) return -1;
        return front.data;
    }

    // empty check
    boolean isEmpty() {
        return front == null;
    }

    // display
    void printQueue() {
        Node temp = front;
        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
        System.out.println();
    }
}

class StackUsingQueues {

    MyQueue q1 = new MyQueue();
    MyQueue q2 = new MyQueue();

    void push(int x) {

        while (!q1.isEmpty()) {
            q2.add(q1.remove());
        }

        q1.add(x);

        while (!q2.isEmpty()) {
            q1.add(q2.remove());
        }
    }

    // POP
    int pop() {
        if (q1.isEmpty()) {
            System.out.println("Stack Underflow");
            return -1;
        }
        return q1.remove();
    }

    // PEEK
    int top() {
        if (q1.isEmpty()) return -1;
        return q1.peek();
    }

    // DISPLAY
    void display() {
        q1.printQueue();
    }
}

public class StackUsingLinkedListMain {

    public static void main(String[] args) {

        StackUsingQueues stack = new StackUsingQueues();

        stack.push(10);
        stack.push(20);
        stack.push(30);
        stack.push(40);

        System.out.print("Stack: ");
        stack.display();

        System.out.println("Top: " + stack.top());

        System.out.println("Pop: " + stack.pop());
        System.out.print("After Pop: ");
        stack.display();
    }
}
