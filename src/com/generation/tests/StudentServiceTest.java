package com.generation.tests;

import com.generation.model.Student;
import com.generation.service.StudentService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;

import static org.junit.jupiter.api.Assertions.*;

class StudentServiceTest {

    private StudentService studentService;
    // Declaring the service to test


    @BeforeEach     //Annotation : Before each test is run, // setUp Instantiates studentService
    void setUp(){
        studentService = new StudentService();
    }

    @org.junit.jupiter.api.Test
    @DisplayName("Student 001,Joan Arc Successfully Found")     // Annotation: displays the description of the test
    void findStudent() {
        //Upon finding student 001
        Student student = studentService.findStudent("001");

        //Succeed
        assertNotNull(student, "Student 001 is found.");
        assertEquals("Joan Arc", student.getName(),"Name of the Student is Joan Arc.");
    }

    @org.junit.jupiter.api.Test
    @DisplayName("Student 001, 002, 003 are subscribed to the Platform")
    void isSubscribed() {
        assertTrue(studentService.isSubscribed("001"));
        assertTrue(studentService.isSubscribed("002"));
        assertTrue(studentService.isSubscribed("003"));
    }

    @org.junit.jupiter.api.Test
    @DisplayName("Student 004 is not subscribed to the Platform")
    void isNotSubscribed() {
        assertFalse(studentService.isSubscribed("004"));

    }


}