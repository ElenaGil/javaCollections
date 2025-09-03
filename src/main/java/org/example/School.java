package org.example;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class School {
    private String schoolName;
    private Map<Student, String> students = new HashMap<>();

    public School(String schoolName) {
        this.schoolName = schoolName;
    }

    public void addStudent(Student student) {
        students.put(student, schoolName);
    }

    public void addStudents(List<Student> newStudents) {
        newStudents.forEach(person -> students.put(person, schoolName));
    }

    public void removeStudent(Student student) {
        students.remove(student);
    }

    public void removeStudentByID(int studentID) {
        students.keySet().removeIf(student -> student.getStudentID() == studentID);
    }

    public void getStudentByID(int studentID) {
        System.out.println();
        students.keySet().forEach( person -> {
            if (person.getStudentID() == studentID) {
                System.out.print(">>> With ID = " + studentID + " in the school " + schoolName + " found the " + person);
            }
        });

        System.out.println("!!! Student with ID = " + studentID + " in the school " + schoolName + " not found!");
    }

    public void getAllStudents() {
        System.out.println();
        System.out.println("_____ School " + schoolName + " has this students:_____");
        students.keySet().forEach(System.out::println);
    }

    public String getSchoolName() {
        return schoolName;
    }

    public void setSchoolName(String schoolName) {
        this.schoolName = schoolName;
    }

    public Map<Student, String> getStudents() {
        return students;
    }

    public void setStudents(Map<Student, String> students) {
        this.students = students;
    }
}
