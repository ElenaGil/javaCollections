package org.example;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        School school1 = new School("ABC");
        List<Student> students = new ArrayList<>();

        school1.addStudent(new Student("Jack", "Walker", 5));
        school1.getAllStudents();

        students.add(new Student("Peter", "Hase", 1));
        students.add(new Student("Anna", "Schmidt", 2));
        students.add(new Student("Tom", "Mueller", 3));
        students.add(new Student("Eva", "Krieger", 4));

        school1.addStudents(students);
        school1.getAllStudents();

        school1.getStudentByID(3);
        school1.getStudentByID(30);

        System.out.println();
        school1.removeStudent(students.getFirst());
        school1.getAllStudents();

        school1.removeStudentByID(3);
        school1.getAllStudents();
    }
}