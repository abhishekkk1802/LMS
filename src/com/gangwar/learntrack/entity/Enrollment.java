package com.gangwar.learntrack.entity;

import com.gangwar.learntrack.enums.EnrollmentStatus;

public class Enrollment {

        private int id;
        private int studentId;
        private int courseId;
        private String enrollmentDate;
        private EnrollmentStatus status;

        public void setId(int id) {
                this.id = id;
        }

        public void setStudentId(int studentId) {
                this.studentId = studentId;
        }

        public void setEnrollmentDate(String enrollmentDate) {
                this.enrollmentDate = enrollmentDate;
        }

        public void setStatus(EnrollmentStatus status) {
                this.status = status;
        }

        public void setCourseId(int courseId){
                this.courseId = courseId;
        }

        public int getId() {
                return id;
        }

        public int getStudentId() {
                return studentId;
        }

        public int getCourseId(){
                return courseId;
        }

        public String getEnrollmentDate() {
                return enrollmentDate;
        }

        public EnrollmentStatus getStatus() {
                return status;
        }

}

