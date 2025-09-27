package main;

import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

/**
 * The AdministratorInterface class serves as the main entry point for the application.
 * It provides a command-line menu for an administrator to interact with the
 * StudentManagement system. It handles user input and displays information.
 */
public class AdministratorInterface {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        while (running) {
            System.out.println("\n--- Student Management System ---");
            System.out.println("1. Add a New Student");
            System.out.println("2. Update Student Information");
            System.out.println("3. View Student Details");
            System.out.println("4. View All Students");
            System.out.println("5. Exit");
            System.out.print("Please select an option: ");

            try {
                int choice = scanner.nextInt();
                scanner.nextLine(); // Consume the newline character

                switch (choice) {
                    case 1:
                        addStudent(scanner);
                        break;
                    case 2:
                        updateStudent(scanner);
                        break;
                    case 3:
                        viewStudent(scanner);
                        break;
                    case 4:
                        viewAllStudents();
                        break;
                    case 5:
                        running = false;
                        System.out.println("Exiting the system. Goodbye!");
                        break;
                    default:
                        System.out.println("Invalid option. Please choose a number between 1 and 5.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Error: Invalid input. Please enter a number.");
                scanner.nextLine(); // Clear the invalid input from the scanner
            }
        }
        scanner.close();
    }

    private static void addStudent(Scanner scanner) {
        try {
            System.out.print("Enter Student Name: ");
            String name = scanner.nextLine();
            System.out.print("Enter Student ID (must be a number): ");
            int id = scanner.nextInt();
            System.out.print("Enter Student Age (must be a number): ");
            int age = scanner.nextInt();
            scanner.nextLine(); // Consume newline
            System.out.print("Enter Student Grade: ");
            String grade = scanner.nextLine();

            // Check if student ID already exists
            if (StudentManagement.findStudentById(id) != null) {
                System.out.println("Error: A student with ID " + id + " already exists.");
                return;
            }

            Student newStudent = new Student(name, id, age, grade);
            StudentManagement.addStudent(newStudent);
            System.out.println("Student added successfully!");
        } catch (InputMismatchException e) {
            System.out.println("Error: Invalid input. ID and Age must be numbers.");
            scanner.nextLine(); // Clear the buffer
        }
    }

    private static void updateStudent(Scanner scanner) {
        try {
            System.out.print("Enter the ID of the student to update: ");
            int id = scanner.nextInt();
            scanner.nextLine(); // Consume newline

            if (StudentManagement.findStudentById(id) == null) {
                System.out.println("Error: Student with ID " + id + " not found.");
                return;
            }

            System.out.print("Enter new Student Name: ");
            String newName = scanner.nextLine();
            System.out.print("Enter new Student Age: ");
            int newAge = scanner.nextInt();
            scanner.nextLine(); // Consume newline
            System.out.print("Enter new Student Grade: ");
            String newGrade = scanner.nextLine();

            boolean success = StudentManagement.updateStudent(id, newName, newAge, newGrade);
            if (success) {
                System.out.println("Student information updated successfully!");
            }
        } catch (InputMismatchException e) {
            System.out.println("Error: Invalid input. ID and Age must be numbers.");
            scanner.nextLine(); // Clear the buffer
        }
    }

    private static void viewStudent(Scanner scanner) {
        try {
            System.out.print("Enter the ID of the student to view: ");
            int id = scanner.nextInt();
            scanner.nextLine(); // Consume newline

            Student student = StudentManagement.findStudentById(id);
            if (student != null) {
                System.out.println("--- Student Details ---");
                System.out.println(student);
            } else {
                System.out.println("Error: Student with ID " + id + " not found.");
            }
        } catch (InputMismatchException e) {
            System.out.println("Error: Invalid input. ID must be a number.");
            scanner.nextLine(); // Clear the buffer
        }
    }
    
    private static void viewAllStudents() {
        List<Student> students = StudentManagement.getAllStudents();
        if (students.isEmpty()) {
            System.out.println("No students have been added to the system yet.");
        } else {
            System.out.println("\n--- All Student Records ---");
            for (Student student : students) {
                System.out.println(student);
            }
            System.out.println("-------------------------");
        }
    }
}