package com.gangwar.learntrack.entity;

import com.gangwar.learntrack.util.IdGenerator;

public class Person {
    protected int id;
    protected String firstName;
    protected String lastName;
    protected String email;

    Person(String firstName,String lastName,String email){
        this.id = IdGenerator.getNextStudentId();
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
    }

    Person(String firstName,String lastName){
        this.id = IdGenerator.getNextStudentId();
        this.firstName = firstName;
        this.lastName = lastName;
    }

    public String getDisplayName(){
        return "Person: " + firstName + " " + lastName;
    }
}
