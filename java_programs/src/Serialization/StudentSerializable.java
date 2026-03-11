package Serialization;

import java.io.*;
import java.util.*;

public class StudentSerializable {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        ArrayList<Student> list = new ArrayList<>();

        for(int i = 0; i < 2; i++) {
            System.out.print("Enter roll no.: ");
            int roll = sc.nextInt();

            System.out.println("Enter marks: ");
            int marks = sc.nextInt();

            list.add(new Student(roll, marks));
        }

        FileOutputStream fos = new FileOutputStream("student.txt");
        ObjectOutputStream oos = new ObjectOutputStream(fos);
        oos.writeObject(list);
        oos.close();
        fos.close();

        FileInputStream fis = new FileInputStream("student.txt");
        ObjectInputStream ois = new ObjectInputStream(fis);
        ArrayList<Student> arr = (ArrayList<Student>) ois.readObject();
        ois.close();
        fis.close();

        for(Student s : arr) {
            System.out.println(s.roll + " got " + s.marks);
        }

        System.out.print("Enter roll no. to search: ");
        int search = sc.nextInt();
        boolean flag = false;

        for(Student s : arr) {
            if(s.roll == search) {
                System.out.println(s.marks);
                flag = true;
            }
        }

        if(flag) System.out.println("Not found");
    }
}
