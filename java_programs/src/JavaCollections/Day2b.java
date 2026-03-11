package JavaCollections;

import java.util.*;

public class Day2b {
    public static void getStudent(String studentName, String username, int marks, boolean pdfDownloaded) {
        System.out.println();
        System.out.println("Student: " + studentName);
        System.out.println("Username: " + username);
        System.out.println("Total Semester Marks: " + marks);
        System.out.println("PDF Downloaded: " + (pdfDownloaded ? "Yes" : "No"));
        System.out.println();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter student name: ");
        String studentName = sc.nextLine();
        System.out.print("Enter username: ");
        String username = sc.nextLine();
        System.out.print("Enter password: ");
        String password = sc.nextLine();

        List<String> usernames = new ArrayList<>();
        List<String> passwords = new ArrayList<>();
        List<Integer> marksList = new ArrayList<>();
        List<Boolean> pdfStatus = new ArrayList<>();

        usernames.add(username);
        passwords.add(password);
        marksList.add(0);
        pdfStatus.add(false);

        System.out.println("Registration successful!");

        System.out.print("\nEnter login username: ");
        String loginUser = sc.nextLine();
        System.out.print("Enter login password: ");
        String loginPass = sc.nextLine();

        int index = -1;
        for (int i = 0; i < usernames.size(); i++) {
            if (usernames.get(i).equals(loginUser) && passwords.get(i).equals(loginPass)) {
                index = i;
                break;
            }
        }

        if (index != -1) {
            System.out.println("Login successful!");

            System.out.println("\nOpening Study Material (PDF)...");
            System.out.print("Do you want to download PDF? (yes/no): ");
            String choice = sc.nextLine();
            if (choice.equalsIgnoreCase("yes")) {
                pdfStatus.set(index, true);
                System.out.println("PDF downloaded successfully!");
            }

            System.out.print("\nEnter total semester marks: ");
            int marks = sc.nextInt();
            sc.nextLine();
            marksList.set(index, marks);

            getStudent(studentName, usernames.get(index), marksList.get(index), pdfStatus.get(index));

        } else {
            System.out.println("Invalid login credentials!");
        }
    }
}
