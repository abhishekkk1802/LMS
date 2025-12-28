package com.gangwar.learntrack;

import com.gangwar.learntrack.entity.Course;
import com.gangwar.learntrack.entity.Student;
import com.gangwar.learntrack.enums.EnrollmentStatus;
import com.gangwar.learntrack.service.CourseService;
import com.gangwar.learntrack.service.EnrollmentService;
import com.gangwar.learntrack.service.StudentService;

import java.util.Scanner;

public class Main {

    static StudentService studentService = new StudentService();
    static CourseService courseService = new CourseService();
    static EnrollmentService enrollmentService = new EnrollmentService();
    static Scanner scanner = new Scanner(System.in);


    static void main(){
        while (true){
            LMSMenu();
            int userInput;
            userInput = scanner.nextInt();
            if(userInput == 0)break;
            processUserInput(userInput);
        }
    }

    private static void LMSMenu(){
        System.out.println("***********************************************************************");
        System.out.println("Enter any of the below Integer to run the LearningManagementApplication");
        System.out.println("For Student Management");
        System.out.println("To Add new Student Input/Enter the number : 1");
        System.out.println("To View all the students Input/Enter the number : 2");
        System.out.println("To Search the student by ID Input/Enter the number : 3");
        System.out.println("To deactivate the student Input/Enter the number : 4");
        System.out.println("For Course Management");
        System.out.println("TO Add New Course Input/Enter the number : 5");
        System.out.println("To View All the Courses Input/Enter the number : 6");
        System.out.println("To Activate/Deactivate a Course Input/Enter the number : 7");
        System.out.println("For Enrollment Management");
        System.out.println("To Enroll a Student in a Course Input/Enter the number : 8");
        System.out.println("To View all the Enrollments for the student Input/Enter the number : 9");
        System.out.println("To Mark Enrollment As completed/Cancelled Input/Enter the number : 10");
        System.out.println("-----------------------------------------------------------------------");
        System.out.println("Enter only the number btw 1-10 to run the Application and 0 to terminate the process");
        System.out.println("Enter \"0\" to terminate the Application running process");
        System.out.println("------------------------------------------------------------------------");
        System.out.println("**********************************************************************");
    }

    static void processUserInput(int userInput){

        switch (userInput){
            case 1:
                addNewStudent();
                return;
            case 2:
                viewAllStudents();
                return;
            case 3:
                searchStudentById();
                return;
            case 4:
                deactivateStudent();
                return;
            case 5:
                addNewCourse();
                return;
            case 6:
                viewAllCourses();
                return;
            case 7:
                changeCourseState();
                return;
            case 8:
                enrollStudentInCourse();
                return;
            case 9:
                viewAllEnrollmentOfStudent();
                return;
            case 10:
                markEnrollmentStatus();
        }

    }

    private static void addNewStudent(){
        System.out.println("Enter first name: ");
        String firstName = scanner.next();
        System.out.println("Enter last name: ");
        String lastName = scanner.next();
        System.out.println("Enter Email: ");
        String email = scanner.next();
        System.out.println("Enter Batch: ");
        String batch = scanner.next();
        Student student = new Student(firstName,lastName,batch,email,true);
        studentService.addStudent(student);
    }

    private static void viewAllStudents() {
        studentService.listStudents();
    }

    private static void searchStudentById(){
        System.out.println("Enter the Id of the student: ");
        int id = scanner.nextInt();
        studentService.searchStudentById(id);
    }

    private static void deactivateStudent(){
        System.out.println("Enter Student Id to deactivate");
        int id = scanner.nextInt();
        studentService.deactivateStudent(id);
    }

    private static void addNewCourse(){
        System.out.println("Enter Course Details:--------");
        System.out.println("Enter Course Name: ");
        scanner.nextLine();
        String courseName = scanner.next();
        System.out.println("Enter course Description: ");
        String description =  scanner.next();
        System.out.println("Enter course duration in no of weeks: ");
        scanner.nextLine();
        int noOfWeeks = scanner.nextInt();
        Course course = new Course(courseName, description, noOfWeeks);
        courseService.addNewCourse(course);
    }

    private static void viewAllCourses(){
        courseService.viewCourses();
    }

    private static void changeCourseState(){
        System.out.println("Enter CourseId in which you want to make a change: ");
        int courseId = scanner.nextInt();
        System.out.println("Enter true to activate the course and false to deactivate the course: ");
        boolean flag = scanner.nextBoolean();
        courseService.changeCourseState(courseId,flag);
    }

    private static void enrollStudentInCourse(){
        System.out.println("Enter studentId to enroll: ");
        int studentId = scanner.nextInt();
        System.out.println("Enter CourseId to enroll: ");
        int courseId = scanner.nextInt();
        enrollmentService.enrollmentStudentInCourse(studentId,courseId);
    }

    private static void viewAllEnrollmentOfStudent(){
        System.out.println("Enter studentId whom you want to see the course Enrollment");
        int studentId = scanner.nextInt();
        enrollmentService.studentEnrollments(studentId);
    }

    private static void markEnrollmentStatus(){
        System.out.println("Enter the enrollment Id for which you want to change the status");
        int enrollmentId = scanner.nextInt();
        System.out.println("Enter status (ACTIVE / COMPLETED / CANCELLED):");
        String inputStatus = scanner.next().toUpperCase();

        try {
            EnrollmentStatus status = EnrollmentStatus.valueOf(inputStatus);
            enrollmentService.markEnrollmentStatus(enrollmentId, status);
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid status! Allowed values are:");
            for (EnrollmentStatus s : EnrollmentStatus.values()) {
                System.out.println("- " + s);
            }
        }
    }
}

