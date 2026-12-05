package com.airtribe.learntrack.entity;

public class Student extends Person{
    private String batch;
    private boolean active;

    // Constructor without email
    public Student(int id, String firstName,
                   String lastName, String batch) {

        super(id, firstName, lastName, "");
        this.batch = batch;
        this.active = true;
    }

    public Student(int id, String firstName,
                   String lastName, String email, String batch) {

        super(id, firstName, lastName, email);
        this.batch = batch;
        this.active = true;
    }

    @Override
    public String getDisplayName() {
        return "Student: " + super.getDisplayName();
    }

    public String getBatch() {
        return batch;
    }

    public void setBatch(String batch) {
        this.batch = batch;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    @Override
    public String toString() {
        return "ID: " + getId()
                + " | Name: " + getDisplayName()
                + " | Email: " + getEmail()
                + " | Batch: " + batch
                + " | Active: " + active;
    }
}
