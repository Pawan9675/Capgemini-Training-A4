package JavaCollections;

import java.util.*;

public class Day1b {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<String> studentList = new ArrayList<>();

        System.out.print("Enter number of students to add: ");
        int n = sc.nextInt();
        sc.nextLine();

        for (int i = 0; i < n; i++) {
            System.out.print("Enter student name: ");
            String name = sc.nextLine();
            studentList.add(name);
        }
        System.out.println("Student List after add: " + studentList);


        System.out.print("Enter index to update (0-based): ");
        int index = sc.nextInt();
        sc.nextLine();
        if (index >= 0 && index < studentList.size()) {
            System.out.print("Enter new name: ");
            String newName = sc.nextLine();
            studentList.set(index, newName);
            System.out.println("Student List after update: " + studentList);
        }
        else {
            System.out.println("Invalid index!");
        }


        System.out.print("Enter name to remove: ");
        String removeName = sc.nextLine();
        boolean isRemoved = studentList.remove(removeName);

        if (isRemoved) {
            System.out.println(removeName + " removed successfully.");
        } else {
            System.out.println(removeName + " not found in list.");
        }
        System.out.println("Student List after remove: " + studentList);

    }
}
