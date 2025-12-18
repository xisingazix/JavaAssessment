package com.generation.model;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Student
    extends Person
    implements Evaluation
{
    private double average;
    private double grade;

    private final List<Course> courses = new ArrayList<>();

    private final Map<String, Course> approvedCourses = new HashMap<>();

    public Student( String id, String name, String email, Date birthDate )
    {
        super( id, name, email, birthDate );
    }

    public void enrollToCourse( Course course )
    {
        //TODO implement this method
        //check if the courses(ArrayList does not contain the course (avoid duplicates)
        if(!courses.contains(course)) {
            // add the course into the courses ArrayList
            courses.add(course);
            // put the course as an approved course in approvedCourse HashMap
            registerApprovedCourse(course);
        }
    }

    public void registerApprovedCourse( Course course )
    {
        approvedCourses.put( course.getCode(), course );
    }

    public boolean isCourseApproved( String courseCode )
    {
        //TODO implement this method
        // approvedCourses as a Hashmap is stored in key: value pair
        // what should isCourseApproved return true/false
        return approvedCourses.containsKey(courseCode);
        // checks the key pass in(courseCode) with the hashMap, if course is inside the map ,return true

    }

    // CHALLENGE IMPLEMENTATION: Read README.md to find instructions on how to solve. 
    public List<Course> findPassedCourses( Course course )
    {
        //TODO implement this method
        return null;
    }

    public boolean isAttendingCourse( String courseCode )
    {
        //TODO implement this method
        // since courseCode is passed in, we need check within each course for the courseCode(For ArrayList Method)
        for(Course course : courses) {
            if(course.getCode() == courseCode)
                return true;
        }
        return false;
    }

    @Override
    public double getAverage()
    {
        return average;
    }

    public void setGrade(double grade){
        this.grade += grade;  // compile the credits of the student
    }

    public double getGrade(){
        return  grade;
    }
    @Override
    public List<Course> getApprovedCourses()
    {
        //TODO implement this method
        // return the courses ArrayList
        return courses;
    }

    @Override
    public String toString()
    {
        return "Student {" + super.toString() + "}";
    }
}
