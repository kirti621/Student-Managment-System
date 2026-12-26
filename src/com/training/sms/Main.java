package com.training.sms;

import java.util.List;
import java.util.Scanner;

public class Main {
    private static final Scanner sc = new Scanner(System.in);
    private static final StudentDAO studentDAO = new StudentDAO();

    public static void main(String[] args) {
        int choice;

        do {
            showMenu();
            choice = readInt("Enter your choice: ");

            switch (choice) {
                case 1:
                    addStudent();
                    break;
                case 2:
                    viewAllStudents();
                    break;
                case 3:
                    searchStudent();
                    break;
                case 4:
                    updateStudent();
                    break;
                case 5:
                    deleteStudent();
                    break;
                case 0:
                    System.out.println("Thank you for using Student Management System.");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        } while (choice != 0);

        sc.close();
    }

    private static void showMenu() {
        System.out.println("\n========== STUDENT MANAGEMENT SYSTEM ==========");
        System.out.println("1. Add Student");
        System.out.println("2. View All Students");
        System.out.println("3. Search Student by ID");
        System.out.println("4. Update Student");
        System.out.println("5. Delete Student");
        System.out.println("0. Exit");
        System.out.println("================================================");
    }

    private static void addStudent() {
        System.out.println("\n--- Add Student ---");
        String name = readText("Name: ");
        String email = readText("Email: ");
        String course = readText("Course: ");
        double fees = readDouble("Fees: ");

        Student student = new Student(name, email, course, fees);
        if (studentDAO.addStudent(student)) {
            System.out.println("Student added successfully.");
        } else {
            System.out.println("Student was not added.");
        }
    }

    private static void viewAllStudents() {
        System.out.println("\n--- Student List ---");
        List<Student> students = studentDAO.getAllStudents();

        if (students.isEmpty()) {
            System.out.println("No student records found.");
            return;
        }

        System.out.printf("%-5s %-22s %-28s %-16s %10s%n",
                "ID", "NAME", "EMAIL", "COURSE", "FEES");
        System.out.println("--------------------------------------------------------------------------------");
        for (Student student : students) {
            System.out.println(student);
        }
    }

    private static void searchStudent() {
        System.out.println("\n--- Search Student ---");
        int id = readInt("Enter student ID: ");
        Student student = studentDAO.getStudentById(id);

        if (student == null) {
            System.out.println("Student not found.");
        } else {
            System.out.printf("%-5s %-22s %-28s %-16s %10s%n",
                    "ID", "NAME", "EMAIL", "COURSE", "FEES");
            System.out.println(student);
        }
    }

    private static void updateStudent() {
        System.out.println("\n--- Update Student ---");
        int id = readInt("Enter student ID to update: ");
        Student existing = studentDAO.getStudentById(id);

        if (existing == null) {
            System.out.println("Student not found.");
            return;
        }

        System.out.println("Enter the updated details:");
        String name = readText("Name: ");
        String email = readText("Email: ");
        String course = readText("Course: ");
        double fees = readDouble("Fees: ");

        Student updated = new Student(id, name, email, course, fees);
        if (studentDAO.updateStudent(updated)) {
            System.out.println("Student updated successfully.");
        } else {
            System.out.println("No record was updated.");
        }
    }

    private static void deleteStudent() {
        System.out.println("\n--- Delete Student ---");
        int id = readInt("Enter student ID to delete: ");
        String confirm = readText("Are you sure? (yes/no): ");

        if (confirm.equalsIgnoreCase("yes")) {
            if (studentDAO.deleteStudent(id)) {
                System.out.println("Student deleted successfully.");
            } else {
                System.out.println("Student not found or could not be deleted.");
            }
        } else {
            System.out.println("Delete cancelled.");
        }
    }

    private static String readText(String prompt) {
        System.out.print(prompt);
        return sc.nextLine().trim();
    }

    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid whole number.");
            }
        }
    }

    private static double readDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                double value = Double.parseDouble(sc.nextLine().trim());
                if (value < 0) {
                    System.out.println("Value cannot be negative.");
                } else {
                    return value;
                }
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }
}
