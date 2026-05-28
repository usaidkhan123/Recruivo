package com.mycompany.recruivo1.models;

import java.util.List;

/**
 * Class representing a full-time job.
 */
public class FullTimeJob extends JobPosting {
    private double salary;

    public FullTimeJob(String title, List<String> requiredSkills, String deadline, double salary) {
        super(title, requiredSkills, deadline);
        this.salary = salary;
    }

    @Override
    public double calculateMatchScore(Applicant a) {
        if (getRequiredSkills() == null || getRequiredSkills().isEmpty()) {
            return 100.0;
        }
        long matched = a.getSkills().stream()
                .filter(getRequiredSkills()::contains)
                .count();
        return (matched * 100.0) / getRequiredSkills().size();
    }

    public double getSalary() { return salary; }
    public void setSalary(double salary) { this.salary = salary; }
}
