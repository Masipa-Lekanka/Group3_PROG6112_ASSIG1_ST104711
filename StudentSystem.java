/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package JavaApplication;

/**
 *
 * @author lab_services_student
 */
// Parent class to represent a person (used for inheritance)
import java.util.Scanner;

// =================== Person Class ===================
class Person {
    private String name;
    private String id;

    public Person(String name, String id) {
        this.name = name;
        this.id = id;
    }

    public String getName() { return name; }
    public String getId() { return id; }

    public void setName(String name) { this.name = name; }
    public void setId(String id) { this.id = id; }
}

// =================== Student Class ===================
class Student extends Person {
    private int[] marks;

    public Student(String name, String id, int[] marks) {
        super(name, id);
        this.marks = marks != null ? marks.clone() : new int[0];
    }

    public double calculateAverage() {
        if (marks.length == 0) return 0.0;
        int sum = 0;
        for (int m : marks) sum += m;
        return (double) sum / marks.length;
    }

    public void displayStudent() {
        System.out.println("----------------------------");
        System.out.println("Student Name: " + getName());
        System.out.println("Student ID: " + getId());
        System.out.print("Marks: ");
        for (int m : marks) System.out.print(m + " ");
        System.out.println("\nAverage: " + String.format("%.2f", calculateAverage()));
        System.out.println("----------------------------");
    }
    public int[] getMarks() {
    return marks.clone();
}
}

// =================== StudentManager Class ===================
class StudentManager {
    private Student[] students;
    private int count;

    public StudentManager(int size) {
        if (size <= 0) size = 1;
        students = new Student[size];
        count = 0;
    }

    public void addStudent(Student s) {
        if (count < students.length) {
            students[count++] = s;
        } else {
            System.out.println("⚠ Student list is full!");
        }
    }

    public void displayReport() {
        System.out.println("\n=== STUDENT REPORT ===");
        if (count == 0) {
            System.out.println("No students to display.");
            return;
        }
        for (int i = 0; i < count; i++) {
            students[i].displayStudent();
        }
    }

    public Student findTopStudent() {
        if (count == 0) return null;
        Student top = students[0];
        for (int i = 1; i < count; i++) {
            if (students[i].calculateAverage() > top.calculateAverage()) {
                top = students[i];
            }
        }
        return top;
    }
}

// =================== StudentSystem (Main Class) ===================
public class StudentSystem {
    private static Scanner sc = new Scanner(System.in);
    private static StudentManager manager = new StudentManager(10);

    public static void main(String[] args) {
        while (true) {
            showMenu();
            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1 -> addStudent();
                case 2 -> showReport();
                case 3 -> showTopStudent();
                case 4 -> { exitProgram(); return; }
                default -> System.out.println("Invalid choice! Try again.");
            }
        }
    }

    private static void showMenu() {
        System.out.println("\n===== STUDENT MANAGEMENT SYSTEM =====");
        System.out.println("1. Add Student");
        System.out.println("2. Show All Students Report");
        System.out.println("3. Show Top Student");
        System.out.println("4. Exit");
        System.out.print("Enter your choice: ");
    }

    private static void addStudent() {
        System.out.print("Enter name: ");
        String name = sc.nextLine();

        System.out.print("Enter ID: ");
        String id = sc.nextLine();

        System.out.print("How many marks to enter? ");
        int n = sc.nextInt();
        int[] marks = new int[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Enter mark " + (i + 1) + ": ");
            marks[i] = sc.nextInt();
        }

        Student s = new Student(name, id, marks);
        manager.addStudent(s);
        System.out.println("✅ Student added successfully!");
    }

    private static void showReport() {
        manager.displayReport();
    }

    private static void showTopStudent() {
        Student top = manager.findTopStudent();
        if (top != null) {
            System.out.println("\n=== TOP STUDENT ===");
            top.displayStudent();
        } else {
            System.out.println("⚠ No students available.");
        }
    }

    private static void exitProgram() {
        System.out.println("Exiting program. Goodbye!");
        sc.close();
    }
}




