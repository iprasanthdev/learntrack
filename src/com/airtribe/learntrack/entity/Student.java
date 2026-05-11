package com.airtribe.learntrack.entity;

public class Student extends Person {
    private String batch;
    private boolean active;

    // Default constructor
    public Student() {
        super();
        this.active = true;
    }

    // Parameterized constructor including email
    public Student(Integer id, String firstName, String lastName, String email, String batch) {
        super(id, firstName, lastName, email);
        setBatch(batch);
        this.active = true;
    }

    // Parameterized constructor without email (Constructor overloading example)
    public Student(Integer id, String firstName, String lastName, String batch) {
        super(id, firstName, lastName, null);
        setBatch(batch);
        this.active = true;
    }

    public String getBatch() {
        return batch;
    }

    public void setBatch(String batch) {
        if (batch == null || batch.trim().isEmpty()) {
            throw new IllegalArgumentException("Batch cannot be null or empty");
        }
        this.batch = batch;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    // Overriding a method from Person
    @Override
    public String getDisplayName() {
        String displayBatch = this.batch != null ? this.batch : "N/A";
        return super.getDisplayName() + " (Student - Batch: " + displayBatch + ")";
    }

    @Override
    public String toString() {
        return "Student [ID=" + getId() + ", Name=" + getDisplayName() + ", Email=" + getEmail() + ", Active=" + active + "]";
    }
}
