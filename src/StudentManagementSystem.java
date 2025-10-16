import java.util.ArrayList;
import java.util.Scanner;

// Represents a single student with a name, ID, and grade
class Student {
    private String name;
    private int id;
    private String grade;

    public Student(String name, int id, String grade) {
        this.name = name;
        this.id = id;
        this.grade = grade;
    }

    public String getName() {
        return name;
    }

    public int getId() {
        return id;
    }

    public String getGrade() {
        return grade;
    }

    @Override
    public String toString() {
        return "ID: " + id + ", Name: " + name + ", Grade: " + grade;
    }
}

// Manages all operations related to students
public class StudentManagementSystem {
    private ArrayList<Student> studentList = new ArrayList<>();
    private int nextId = 1; // To auto-generate student IDs

    // Adds a new student to the list
    public void addStudent(String name, String grade) {
        Student newStudent = new Student(name, nextId, grade);
        studentList.add(newStudent);
        nextId++; // Increment ID for the next student
        System.out.println("Student added successfully: " + newStudent);
    }

    // Displays all students in the list
    public void viewAllStudents() {
        System.out.println("\n--- All Students ---");
        if (studentList.isEmpty()) {
            System.out.println("No students have been added yet.");
        } else {
            for (Student student : studentList) {
                System.out.println(student);
            }
        }
    }

    // Searches for a student by their ID
    public Student findStudentById(int id) {
        for (Student student : studentList) {
            if (student.getId() == id) {
                return student;
            }
        }
        return null;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        StudentManagementSystem system = new StudentManagementSystem();
        int choice = 0;

        while (choice != 4) {
            System.out.println("\n--- Student Management System Menu ---");
            System.out.println("1. Add a new student");
            System.out.println("2. View all students");
            System.out.println("3. Search for a student by ID");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            choice = scanner.nextInt();
            scanner.nextLine(); // Consume newline

            switch (choice) {
                case 1:
                    System.out.print("Enter student name: ");
                    String name = scanner.nextLine();
                    System.out.print("Enter student grade (e.g., 'A', 'B+'): ");
                    String grade = scanner.nextLine();
                    system.addStudent(name, grade);
                    break;
                case 2:
                    system.viewAllStudents();
                    break;
                case 3:
                    System.out.print("Enter student ID to search for: ");
                    int searchId = scanner.nextInt();
                    Student foundStudent = system.findStudentById(searchId);
                    if (foundStudent != null) {
                        System.out.println("Student found: " + foundStudent);
                    } else {
                        System.out.println("Student with ID " + searchId + " not found.");
                    }
                    break;
                case 4:
                    System.out.println("Exiting system. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice. Please enter a number between 1 and 4.");
            }
        }
        scanner.close();
    }
}