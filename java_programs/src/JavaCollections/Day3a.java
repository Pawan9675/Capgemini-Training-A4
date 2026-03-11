package JavaCollections;

import java.util.*;

public class Day3a {
    public static void main(String[] args) {
        LinkedList<Integer> list = new LinkedList<>();

        for (int i = 10; i <= 50; i += 10) {
            list.add(i);
        }

        System.out.println("Original List: " + list);

        LinkedList<Integer> reversedList = new LinkedList<>();
        for (int i = list.size() - 1; i >= 0; i--) {
            reversedList.add(list.get(i));
        }

        System.out.println("Reversed List: " + reversedList);
    }
}
