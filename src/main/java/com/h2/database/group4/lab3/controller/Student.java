package com.h2.database.group4.lab3.controller;

import java.util.List;

public class Student {

    private String lastName;
    private String firstName;
    private String middleName;
    private String yearLevel;
    private String course;
    private int numberOfSubjects;
    private boolean regularStudent;
    private List<String> hobbies;

    public String getLastName() {
        return lastName;
    }
    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getFirstName() {
        return firstName;
    }
    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getMiddleName() {
        return middleName;
    }
    public void setMiddleName(String middleName) {
        this.middleName = middleName;
    }

    public String getYearLevel() {
        return yearLevel;
    }
    public void setYearLevel(String yearLevel) {
        this.yearLevel = yearLevel;
    }

    public String getCourse() {
        return course;
    }
    public void setCourse(String course) {
        this.course = course;
    }

    public int getNumberOfSubjects() {
        return numberOfSubjects;
    }
    public void setNumberOfSubjects(int numberOfSubjects) {
        this.numberOfSubjects = numberOfSubjects;
    }

    public boolean isRegularStudent() {
        return regularStudent;
    }
    public void setRegularStudent(boolean regularStudent) {
        this.regularStudent = regularStudent;
    }

    public List<String> getHobbies() {
        return hobbies;
    }
    public void setHobbies(List<String> hobbies) {
        this.hobbies = hobbies;
    }
}
