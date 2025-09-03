package org.example;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {

// School and students
// ========================================================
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

        School school2 = new School("SUPER_SCHOOL");

        school2.addStudent(new Student("Max", "Muster", 11));
        school2.addStudent(new Student("Kalvin", "Groß", 2));
        school2.addStudent(new Student("Peter", "Pan", 30));
        school2.addStudent(new Student("Monika", "Schreibikus", 7));
        school2.getAllStudents();
        school2.getStudentByID(3);
        school2.getStudentByID(30);

// Pharmacy
// ========================================================

        Pharmacy jumbo = new Pharmacy("jumbo");
        Pharmacy doctor = new Pharmacy("doctor");

        jumbo.save(new Medication("Ibuprofen", 8.50, "21.12.2027"));
        jumbo.save(new Medication("Paracetamol", 4.50, "15.12.2028"));
        jumbo.save(new Medication("Nasik", 6.95, "10.11.2027"));
        jumbo.save(new Medication("NeoAngin", 10.50, "05.08.2029"));
        jumbo.save(new Medication("NeoAngin", 10.50, "05.08.2029"));
        jumbo.save(new Medication("Ibuprofen2", 13.50, "14.12.2027"));
        jumbo.save(new Medication("Hustensaft", 5.67, "27.09.2027"));

        doctor.save(new Medication("Ibuprofen", 13.50, "14.12.2027"));
        doctor.save(new Medication("VitaminB", 15.10, "27.09.2028"));

        System.out.println();
        System.out.println(jumbo.getCount());
        System.out.println(jumbo);

        System.out.println(jumbo.find("nasik"));
        System.out.println(jumbo.find("Nasik"));

        System.out.println();
        jumbo.delete("Ibuprofen2");
        System.out.println(jumbo);

        System.out.println(doctor.find("Ibuprofen"));
        System.out.println(doctor);
    }
}