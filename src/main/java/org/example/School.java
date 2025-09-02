package org.example;

import java.util.ArrayList;
import java.util.List;

public class School {
    private final List<Student> students = new ArrayList<Student>();

    public  void addStudent(Student student) {
        students.add(student);
    }

    public  void removeStudent(Student student) {
        students.remove(student);
    }

    public  void removeStudentByID(int studentID) {
        for (Student student : students) {
            if (student.getStudentID() == studentID) {
                removeStudent(student);
            }
        }
    }

    public  void addStudents(List<Student> newStudents) {
        students.addAll(newStudents);
    }

    public  Student getStudentByID(int studentID) {
        for (Student student : students) {
            if (student.getStudentID() == studentID) {
                System.out.print(">>> With ID = " + studentID + " found the ");
                return student;
            }
        }
        System.out.println("Student with ID = " + studentID + " not found!");
        return null;
    }

    public  void getAllStudents() {
        System.out.println("_____ School has this students:_____");
        students.forEach(System.out::println);
    }
}
