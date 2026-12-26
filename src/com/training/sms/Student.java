package com.training.sms;

public class Student {
    private int id;
    private String name;
    private String email;
    private String course;
    private double fees;

    public Student() {
    }

    public Student(String name, String email, String course, double fees) {
        this.name = name;
        this.email = email;
        this.course = course;
        this.fees = fees;
    }

    public Student(int id, String name, String email, String course, double fees) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.course = course;
        this.fees = fees;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getCourse() { return course; }
    public double getFees() { return fees; }

    public void setId(int id) { this.id = id; }
    public void setName(String name) { this.name = name; }
    public void setEmail(String email) { this.email = email; }
    public void setCourse(String course) { this.course = course; }
    public void setFees(double fees) { this.fees = fees; }

    @Override
    public String toString() {
        return String.format("%-5d %-22s %-28s %-16s %10.2f",
                id, name, email, course, fees);
    }
}
