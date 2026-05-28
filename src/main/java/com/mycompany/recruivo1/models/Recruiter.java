package com.mycompany.recruivo1.models;

import java.io.Serializable;
import java.util.List;

/**
 * Class representing a recruiter.
 */
public class Recruiter extends Person implements Serializable {
    private String department;
    private List<String> managedJobTitles;

    public Recruiter(String name, String email, String phone, String department, List<String> managedJobTitles) {
        super(name, email, phone);
        this.department = department;
        this.managedJobTitles = managedJobTitles;
    }

    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }

    public List<String> getManagedJobTitles() { return managedJobTitles; }
    public void setManagedJobTitles(List<String> managedJobTitles) { this.managedJobTitles = managedJobTitles; }
}
