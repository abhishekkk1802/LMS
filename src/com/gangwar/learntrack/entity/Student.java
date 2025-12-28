package com.gangwar.learntrack.entity;

public class Student extends Person{

    private String batch;
    private boolean active;

   //constructor overloading without email
    public Student(String firstName, String lastName, String batch, boolean active){
        super(firstName,lastName);
        this.batch = batch;
        this.active = active;
    }

    //constructor overloading with email
    public Student(String firstName, String lastName, String batch, String email, boolean active){
        super(firstName,lastName,email);
        this.batch = batch;
        this.active = active;
    }

    @Override
    public String getDisplayName(){
        return "Student: " + firstName + " " + lastName;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setBatch(String batch) {
        this.batch = batch;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    public int getId() {
        return id;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getEmail() {
        return email;
    }

    public String getBatch() {
        return batch;
    }

    public boolean isActive() {
        return active;
    }
}

