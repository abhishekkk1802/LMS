package com.gangwar.learntrack.service;

import com.gangwar.learntrack.entity.Student;

import java.util.ArrayList;

public class StudentService {

    ArrayList<Student> students = new ArrayList<>();

    public void addStudent(Student s){
        students.add(s);
        System.out.println("Student added Successfully");
    }

    public void deactivateStudent(int studentId){
        for(Student currStudent : students){
            if(currStudent.getId() == studentId){
                currStudent.setActive(false);
                System.out.println("Student Deactivated Successfully");
                return;
            }
        }
        System.out.println("Student with Id: " + studentId + " is Not present");
    }

//    public boolean updateStudent(Student student){
//        for (Student currStudent : students) {
//            if (currStudent.getId() == student.getId()) {
//                currStudent.setFirstName(student.getFirstName());
//                currStudent.setLastName(student.getLastName());
//                currStudent.setBatch(student.getBatch());
//                currStudent.setEmail(student.getEmail());
//                currStudent.setActive(student.isActive());
//                System.out.println("Student updated Successfully");
//                return true;
//            }
//        }
//        return false;
//    }

    private void displayStudent(Student s){
        System.out.println("Student with Id: " + s.getId() + "*******************");
        System.out.println("First Name: " + s.getFirstName());
        System.out.println("Last Name: " + s.getLastName());
        System.out.println("Batch: " + s.getBatch());
        System.out.println("Email: " + s.getEmail());
        System.out.println("Active: " + s.isActive());
        System.out.println("--------------------------------------------------------------------");
    }

    public void searchStudentById(int studentId){
        for (Student currStudent : students) {
            if (currStudent.getId() == studentId) {
                displayStudent(currStudent);
                return;
            }
        }
    }

    public void listStudents(){
        System.out.println("********************List Of Students************************");
        for(Student student: students){
            displayStudent(student);
        }
    }
}
