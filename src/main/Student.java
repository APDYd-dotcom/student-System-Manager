package main;



public class Student {
    // Private instance variables to store information unique to each student object.
    private String name;
    private int studentId;
    private int age;
    private String grade;

    /**
     * Constructor to create a new Student object.
     * @param name The student's full name.
     * @param studentId The student's unique ID.
     * @param age The student's age.
     * @param grade The student's current grade (e.g., "A", "B+", "10th Grade").
     */
    public Student(String name, int studentId, int age, String grade) {
        this.name = name;
        this.studentId = studentId;
        this.age = age;
        this.grade = grade;
    }

    // Public getter methods to access private instance variables.
    public String getName() {
        return name;
    }

    public int getStudentId() {
        return studentId;
    }

    public int getAge() {
        return age;
    }

    public String getGrade() {
        return grade;
    }

    // Public setter methods to update private instance variables.
    public void setName(String name) {
        this.name = name;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setGrade(String grade) {
        this.grade = grade;
    }

    /**
     * Overrides the default toString() method to provide a clean,
     * human-readable representation of the student object.
     * @return A formatted string with the student's details.
     */
    @Override
    public String toString() {
        return "Student ID: " + studentId + ", Name: " + name + ", Age: " + age + ", Grade: " + grade;
    }
}