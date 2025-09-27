package main;

import java.util.ArrayList;
import java.util.List;

/**
 * The StudentManagement class is a utility class that handles all business logic.
 * It uses static members because it manages a single, shared list of all students
 * for the entire application. It does not need to be instantiated.
 */
public class StudentManagement {

    // Private static variable to store the list of all students. Shared across the application.
    private static List<Student> studentList = new ArrayList<>();

    /**
     * Adds a new student to the static student list.
     * @param student The Student object to be added.
     */
    public static void addStudent(Student student) {
        studentList.add(student);
    }

    /**
     * Finds a student by their ID. This is a helper method used for viewing and updating.
     * @param studentId The ID of the student to find.
     * @return The Student object if found, otherwise returns null.
     */
    public static Student findStudentById(int studentId) {
        for (Student student : studentList) {
            if (student.getStudentId() == studentId) {
                return student;
            }
        }
        return null; // Return null if no student with the given ID is found.
    }

    /**
     * Updates the information of an existing student identified by their ID.
     * @param studentId The ID of the student to update.
     * @param newName The new name for the student.
     * @param newAge The new age for the student.
     * @param newGrade The new grade for the student.
     * @return true if the update was successful, false if the student was not found.
     */
    public static boolean updateStudent(int studentId, String newName, int newAge, String newGrade) {
        Student studentToUpdate = findStudentById(studentId);
        if (studentToUpdate != null) {
            studentToUpdate.setName(newName);
            studentToUpdate.setAge(newAge);
            studentToUpdate.setGrade(newGrade);
            return true; // Indicates success
        }
        return false; // Indicates student not found
    }

    /**
     * Retrieves the complete list of all students.
     * @return A list of all Student objects.
     */
    public static List<Student> getAllStudents() {
        return studentList;
    }
}