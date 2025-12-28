package com.gangwar.learntrack.service;

import com.gangwar.learntrack.entity.Enrollment;
import com.gangwar.learntrack.enums.EnrollmentStatus;
import com.gangwar.learntrack.util.IdGenerator;

import java.time.LocalDate;
import java.util.ArrayList;

public class EnrollmentService {

    ArrayList<Enrollment> enrollments = new ArrayList<>();

    public void enrollmentStudentInCourse(int studentId, int courseId){
        Enrollment e = new Enrollment();
        String today = String.valueOf(LocalDate.now());
        e.setId(IdGenerator.getEnrollmentIdCounter());
        e.setEnrollmentDate(today);
        e.setCourseId(courseId);
        e.setStudentId(studentId);
        e.setStatus(EnrollmentStatus.ACTIVE);
        enrollments.add(e);
        System.out.println("student with id; " + studentId + " enrolled in a course with id; " + courseId );
    }

    public void studentEnrollments(int studentId){
        for(Enrollment e: enrollments){
            System.out.println("Enrolled Courses by student having Id: " + studentId);
            if(e.getStudentId() == studentId){
                System.out.println(e.getCourseId());
            }
        }
        System.out.println("All the enrolled courses by the student mentioned above");
    }

    public void markEnrollmentStatus(int enrollmentId, EnrollmentStatus status){
        for(Enrollment e: enrollments){
            if(e.getId() == enrollmentId){
                e.setStatus(status);
                System.out.println("Successfully marked enrollment status: " + status);
                return;
            }
        }
        System.out.println("enrollmentId not exists");
    }
}
