package com.gangwar.learntrack.util;

public class IdGenerator {
    private static int studentIdCounter;
    private static int courseIdCounter;
    private static int enrollmentIdCounter;

    public static int getNextStudentId(){
        studentIdCounter+=1;
        return studentIdCounter;
    }

    public static int getNextCourseId(){
        courseIdCounter+=1;
        return courseIdCounter;
    }

    public static int getEnrollmentIdCounter(){
        enrollmentIdCounter+=1;
        return enrollmentIdCounter;
    }
}
