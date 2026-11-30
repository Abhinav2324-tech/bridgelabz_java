/*
 * Uses bounded generics to store and display different types of university
 * courses.
 */
package com.bridgelabz.java_generics;
import java.util.ArrayList;
import java.util.List;

abstract class CourseType {
    String courseName;
    CourseType(String courseName){
        // Store the values needed by the course type.
        this.courseName=courseName;
    }
    public void display(){
        // Print the fields that describe the current object.
        System.out.println(courseName);
    }
}
class ExamCourse extends CourseType{
    ExamCourse(String courseName){
        // Store the values needed by the exam course.
        super(courseName);
    }
}
class AssignmentCourse extends CourseType{
    AssignmentCourse(String courseName){
        // Store the values needed by the assignment course.
        super(courseName);
    }
}
class ResearchCourse extends CourseType{
    ResearchCourse(String courseName){
        // Store the values needed by the research course.
        super(courseName);
    }
}
class Course<T extends CourseType>{
    private List<T> courses=new ArrayList<>();
    public void setCourse(T course){
        courses.add(course);
    }
    public List<T> getCourses(){
        return courses;
    }
}
class UniversityCourseManagement{
    public static void displayCourses(List<? extends CourseType> courses){
        // Visit each course in the courses.
        for(CourseType course : courses){
            course.display();
        }
    }

    public static void main(String[] args) {
        // Run the sample and display the result at the command line.
        Course<ExamCourse> examCourseCourses=new Course<>();
        examCourseCourses.setCourse(new ExamCourse("Java"));
        examCourseCourses.setCourse(new ExamCourse("DSA"));

        Course<AssignmentCourse> assignmentCourses=new Course<>();
        assignmentCourses.setCourse(new AssignmentCourse("Web Dev"));

        Course<ResearchCourse>researchCourses=new Course<>();
        researchCourses.setCourse(new ResearchCourse("AI"));

        displayCourses(examCourseCourses.getCourses());
        displayCourses(assignmentCourses.getCourses());
        displayCourses(researchCourses.getCourses() );
    }
}
