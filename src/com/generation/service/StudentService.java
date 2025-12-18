package com.generation.service;

import com.generation.model.Course;
import com.generation.model.Student;

import java.util.*;

public class StudentService
{
    private final Map<String, Student> students = new HashMap<>();
    private final List<Course> creditedCourse = new ArrayList<>();
    //TODO - generate dummy students
    public StudentService(){
        //dummy data for construction to be removed before shipping
        subscribeStudent(new Student("001", "Joan Arc","whyburnme@hotmail.com", new Date(30/05/1431)));
        subscribeStudent(new Student("002", "Gilgamesh","irule4ever@hotmail.com", new Date(01/04/1300)));
        subscribeStudent(new Student("003", "Hercules","keepdieing@hotmail.com", new Date(12/12/1286)));
    }

    public void subscribeStudent( Student student )
    {
        students.put( student.getId(), student );
    }

    public Student findStudent( String studentId )
    {
        if ( students.containsKey( studentId ) )
        {
            return students.get( studentId );
        }
        return null;
    }

    public boolean isSubscribed( String studentId )
    {   // check if findStudent(studentId) can find the student in the hashmap
      return findStudent(studentId) != null;
        //TODO implement this method


    }

    public void showSummary()
    {
        //TODO implement
        System.out.println("Enrolled Students");
        for(  String key :students.keySet() ){
            //first outer for loop prints out the student's info
            Student student = students.get(key); // using the key to get ALL information of Each student
            System.out.println(student);
            // inner for loop to print out hte courses enrolled by the student
            // Import ArrayList of  ApprovedCourses
            List<Course> enrolledCourses = student.getApprovedCourses();


            if(enrolledCourses.size() > 0) {
                System.out.println("\tEnrolled Courses"); // \t  is indentation
                for (Course course : enrolledCourses) {
                    System.out.println("\t" + course);
                }

            }else{
                System.out.println("\tNo Course Found");
            }
        }
    }

    public void enrollToCourse( String studentId, Course course )
    {   // checks if students hashmap contains the key (studentId)
        if ( students.containsKey( studentId ) )
        {
            students.get( studentId ).enrollToCourse( course );
        }
    }

    public List<Course> getCreditedCourse() {
        return creditedCourse;
    }
    public void setCreditedCourse(Course course){
        if(!creditedCourse.contains(course)){
            creditedCourse.add(course);
        }
        else{System.out.println(course + "have already been graded.");
        }
    }
    // TODO -gradeStudent
    public void gradeStudent(String studentId, Course course ){
        // Find the student by the id

        Student student = students.get(studentId);
        if(!creditedCourse.contains(course)) {  //Checks if the course have already been credited
            student.setGrade(course.getCredits());
            setCreditedCourse(course);
        }else{
            System.out.println("Your graded courses are : ");    // Shows user all courses that are already graded
           for(Course c : creditedCourse ){
               System.out.println(c.getCode());
           }
        }
        if (student.getGrade() < 50) {
            System.out.println(String.format("Total credit of student: %s is %.0f, you will ned %.0f more credits to graduate", studentId, student.getGrade(), 50 - student.getGrade()));
        } else {
            System.out.println("Congratulations! You have enough credits to Graduate!");
        }
    }



}
