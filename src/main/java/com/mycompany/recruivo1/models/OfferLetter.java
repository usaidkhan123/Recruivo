package com.mycompany.recruivo1.models;

/**
 * Class representing an offer letter.
 */
public class OfferLetter extends Letter {
    private String jobTitle;
    private String department;
    private String startDate;
    private double salary;

    public OfferLetter(String recipientName, String jobTitle, String department, String startDate, double salary) {
        this.recipientName = recipientName;
        this.jobTitle = jobTitle;
        this.department = department;
        this.startDate = startDate;
        this.salary = salary;
    }

    @Override
    public String generateContent() {
        return "Dear " + recipientName + ",\n\n"
                + "We are pleased to offer you the position of " + jobTitle + " in the " + department + " department.\n"
                + "Your start date will be " + startDate + ".\n"
                + "Your annual salary will be $" + salary + ".\n\n"
                + "Welcome to the team!\n\n"
                + "Sincerely,\nRecruivo Management System";
    }

    public String getJobTitle() { return jobTitle; }
    public void setJobTitle(String jobTitle) { this.jobTitle = jobTitle; }

    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }

    public String getStartDate() { return startDate; }
    public void setStartDate(String startDate) { this.startDate = startDate; }

    public double getSalary() { return salary; }
    public void setSalary(double salary) { this.salary = salary; }
}
