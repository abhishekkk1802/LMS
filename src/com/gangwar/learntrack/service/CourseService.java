package com.gangwar.learntrack.service;

import com.gangwar.learntrack.entity.Course;

import java.util.ArrayList;

public class CourseService {
    ArrayList<Course> courses = new ArrayList<>();

    public void addNewCourse(Course c){
        courses.add(c);
        System.out.println("Course Added Successfully");
    }

    public void viewCourses(){
        for(Course course: courses){
            System.out.println("Listing Course with Id: " + course.getId());
            System.out.println("courseId: " + course.getId());
            System.out.println("course Name: " + course.getCourseName());
            System.out.println("course desc: " + course.getDescription());
            System.out.println("course duration: " + course.getDurationInWeeks());
        }
        System.out.println("All Courses Listed Successfully");
    }

    public void changeCourseState(int courseId, boolean status){
        for(Course course: courses){
            if(course.getId() == courseId){
                course.setActive(status);
            }
            if(status){
                System.out.println("course with id; " + courseId + " activated successfully");
            }else System.out.println("course with id; " + courseId + " deactivated successfully");
            return;
        }
        System.out.println("course with id; " + courseId + " not found");
    }
}
