/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
 */
package JavaApplication;

import org.junit.Test;
import org.junit.Before;
import static org.junit.Assert.*;

/**
 *
 * @author lab_services_student
 */
public class StudentManagerIT {
    
    public StudentManagerIT() {
    }
    
    private StudentManager manager;

    @Before
    public void setUp() {
        // Initialize StudentManager with capacity 5 before each test
        manager = new StudentManager(5);
    }

    @Test
    public void testAddStudent() {
        int[] marks = {80, 90, 70};
        Student s = new Student("Alice", "S001", marks);

        manager.addStudent(s);

        boolean Expected = true;
        boolean Actual = manager.findTopStudent() != null && manager.findTopStudent().getName().equals("Alice");

        assertTrue(Actual);
        System.out.println("Test add student: " + Actual);
    }

    @Test
    public void testDisplayReport() {
        int[] marks1 = {80, 90};
        int[] marks2 = {70, 60};

        Student s1 = new Student("Alice", "S001", marks1);
        Student s2 = new Student("Bob", "S002", marks2);

        manager.addStudent(s1);
        manager.addStudent(s2);

        // Call displayReport() (no exceptions should occur)
        manager.displayReport();

        boolean Expected = true;
        boolean Actual = manager.findTopStudent().getName().equals("Alice");

        assertTrue(Actual);
        System.out.println("Test display report: " + Actual);
    }

   @Test
    public void testFindTopStudent() {
        int[] marks1 = {80, 90};
        int[] marks2 = {70, 60};

        Student s1 = new Student("Alice", "S001", marks1);
        Student s2 = new Student("Bob", "S002", marks2);

        manager.addStudent(s1);
        manager.addStudent(s2);

        Student topStudent = manager.findTopStudent();

        boolean Expected = true;
        boolean Actual = topStudent != null && topStudent.getName().equals("Alice") 
                         && Math.abs(topStudent.calculateAverage() - 85.0) < 0.01;

        assertTrue(Actual);
        System.out.println("Test find top student: " + Actual);
    }
}


  
