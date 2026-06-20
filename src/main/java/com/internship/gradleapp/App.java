package com.internship.gradleapp;

import com.internship.gradleapp.model.Student;
import com.internship.gradleapp.service.StudentService;

import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

public class App {

    private static final Scanner scanner = new Scanner(System.in);
    private static final StudentService service = new StudentService();

    public static void main(String[] args) {
        System.out.println("==========================================");
        System.out.println("   STUDENT GRADE MANAGEMENT SYSTEM v1.0   ");
        System.out.println("   Welcome to the Java Gradle Project    ");
        System.out.println("==========================================");

        boolean running = true;
        while (running) {
            displayMenu();
            int choice = readInt("Enter your choice");
            System.out.println();

            switch (choice) {
                case 1 -> addStudent();
                case 2 -> addScores();
                case 3 -> displayAllStudents();
                case 4 -> searchStudent();
                case 5 -> displayClassSummary();
                case 6 -> {
                    System.out.println("Thank you for using the system. Goodbye!");
                    running = false;
                }
                default -> System.out.println("Invalid choice. Please enter 1-6.");
            }
        }
        scanner.close();
    }

    private static void displayMenu() {
        System.out.println("\n--- Main Menu ---");
        System.out.println("1. Add a New Student");
        System.out.println("2. Add Scores to a Student");
        System.out.println("3. Display All Students");
        System.out.println("4. Search Student by ID");
        System.out.println("5. Class Performance Summary");
        System.out.println("6. Exit");
    }

    private static void addStudent() {
        System.out.print("Enter student name: ");
        String name = scanner.nextLine().trim();
        try {
            Student student = service.addStudent(name);
            System.out.println("Student added successfully!");
            System.out.printf("ID: %d, Name: %s%n", student.getId(), student.getName());
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void addScores() {
        int id = readInt("Enter student ID");
        if (id < 0) return;

        Student student = service.findStudentById(id);
        if (student == null) {
            System.out.println("Student not found with ID: " + id);
            return;
        }

        System.out.println("Adding scores for: " + student.getName());
        System.out.println("Enter scores one by one (enter -1 to finish):");

        while (true) {
            double score = readDouble("Enter score (0-100)");
            if (score == -1) break;
            if (score < 0 || score > 100) {
                System.out.println("Invalid score. Must be between 0 and 100.");
                continue;
            }
            try {
                service.addScoreToStudent(id, score);
                System.out.printf("Score %.2f added successfully!%n", score);
            } catch (IllegalStateException e) {
                System.out.println("Error: " + e.getMessage());
                break;
            }
        }
    }

    private static void displayAllStudents() {
        List<Student> students = service.getAllStudents();
        if (students.isEmpty()) {
            System.out.println("No students registered yet.");
            return;
        }

        System.out.println("\n+------+----------------------+----------+--------+");
        System.out.printf("| %-4s | %-20s | %-8s | %-6s |%n", "ID", "Name", "Average", "Grade");
        System.out.println("+------+----------------------+----------+--------+");

        for (Student student : students) {
            System.out.println(student);
        }
        System.out.println("+------+----------------------+----------+--------+");
    }

    private static void searchStudent() {
        int id = readInt("Enter student ID to search");
        if (id < 0) return;

        Student student = service.findStudentById(id);
        if (student == null) {
            System.out.println("Student not found with ID: " + id);
            return;
        }

        System.out.println("\n--- Student Details ---");
        System.out.println("ID: " + student.getId());
        System.out.println("Name: " + student.getName());
        System.out.println("Number of Scores: " + student.getScoreCount());
        System.out.printf("Average Score: %.2f%%%n", student.getAverageScore());
        System.out.println("Grade: " + student.getGrade());

        if (student.getScoreCount() > 0) {
            System.out.print("Scores: ");
            double[] scores = student.getScores();
            for (int i = 0; i < scores.length; i++) {
                System.out.printf("%.2f", scores[i]);
                if (i < scores.length - 1) System.out.print(", ");
            }
            System.out.println();
        }
    }

    private static void displayClassSummary() {
        if (service.getStudentCount() == 0) {
            System.out.println("No students registered yet.");
            return;
        }
        System.out.println(service.getClassSummary());
    }

    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt + ": ");
            try {
                int value = scanner.nextInt();
                scanner.nextLine();
                return value;
            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Please enter a number.");
                scanner.nextLine();
            }
        }
    }

    private static double readDouble(String prompt) {
        while (true) {
            System.out.print(prompt + ": ");
            try {
                double value = scanner.nextDouble();
                scanner.nextLine();
                return value;
            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Please enter a number.");
                scanner.nextLine();
            }
        }
    }
}
