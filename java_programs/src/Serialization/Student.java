package Serialization;

import java.io.Serializable;

public class Student implements Serializable {
    int roll;
    double marks;

    Student(int roll, double marks) {
        this.roll = roll;
        this.marks = marks;
    }
}
