
package com.java8features;

import java.util.function.Function;
import java.util.function.Predicate;

public class TestJ8Demo12 {

    static class Student {
        String name;
        int marks;

        public Student(String name, int marks) {
            super();
            this.name = name;
            this.marks = marks;
        }
    }

    public static void main(String[] args) {

        System.out.println("main method started!!");

        // Function: Student input, String output
        Function<Student, String> f1 = (st) -> {
            String grade = "";

            if (st.marks >= 90) {
                grade = "A";
            } else if (st.marks >= 80) {
                grade = "B";
            } else if (st.marks >= 70) {
                grade = "C";
            } else if (st.marks >= 60) {
                grade = "D";
            } else if (st.marks >= 35) {
                grade = "Just passed";
            } else {
                grade = "F";
            }

            return grade;
        };

        // Predicate: checks whether marks are greater than 75
        Predicate<Student> p1 = st -> st.marks > 75;

        Student s2 = new Student("Harsha", 69);
        Student s3 = new Student("Anil", 100);
        Student s4 = new Student("Hema", 56);
        Student s5 = new Student("Sam", 99);

        Student[] students = {s2, s3, s4, s5};

        for (Student s : students) {

            System.out.println(s.name);
            System.out.println(s.marks);

            System.out.println("Grade: " + f1.apply(s));

            System.out.println("Marks greater than 75: " + p1.test(s));

            System.out.println("----------------------");
        }

        System.out.println("main method ended!!");
    }
}
