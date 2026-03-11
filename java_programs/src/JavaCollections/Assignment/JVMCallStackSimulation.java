package JavaCollections.Assignment;

import java.util.*;

public class JVMCallStackSimulation {
    public static void main(String[] args) {
        Stack<String> callStack = new Stack<>();

        callStack.push("main");
        System.out.println("Call Stack: " + callStack);

        callStack.push("login()");
        System.out.println("Call Stack: " + callStack);

        callStack.push("validate()");
        System.out.println("Call Stack: " + callStack);

        callStack.pop();
        System.out.println("Call Stack after return: " + callStack);

        callStack.pop();
        System.out.println("Call Stack after return: " + callStack);

        callStack.pop();
        System.out.println("Call Stack after return: " + callStack);
    }
}

//6369311519