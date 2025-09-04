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
public class StudentIT {
    
    public StudentIT() {
    }


    private Student student1;
    private Student student2;

@Before
    public void setUp() {
        int[] marks1 = {80, 90, 70};
        int[] marks2 = {60, 50, 40};

        student1 = new Student("Alice", "S001", marks1);
        student2 = new Student("Bob", "S002", marks2);
    }

    @Test
    public void testCalculateAverage() {
        assertEquals(80.0, student1.calculateAverage(), 0.01);
        assertEquals(50.0, student2.calculateAverage(), 0.01);
    }

    @Test
    public void testStudentProperties() {
        // Verify student1 properties
        assertEquals("Alice", student1.getName());
        assertEquals("S001", student1.getId());
        assertArrayEquals(new int[]{80, 90, 70}, student1.getMarks());

        // Verify student2 properties
        assertEquals("Bob", student2.getName());
        assertEquals("S002", student2.getId());
        assertArrayEquals(new int[]{60, 50, 40}, student2.getMarks());
    }
}

