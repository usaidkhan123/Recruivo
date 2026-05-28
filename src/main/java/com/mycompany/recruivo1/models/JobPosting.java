package com.mycompany.recruivo1.models;

import java.io.Serializable;
import java.util.List;

/**
 * Abstract class representing a job posting.
 */
public abstract class JobPosting implements Serializable {
    private String title;
    private List<String> requiredSkills;
    private String deadline;

    public JobPosting(String title, List<String> requiredSkills, String deadline) {
        this.title = title;
        this.requiredSkills = requiredSkills;
        this.deadline = deadline;
    }

    public abstract double calculateMatchScore(Applicant a);

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public List<String> getRequiredSkills() { return requiredSkills; }
    public void setRequiredSkills(List<String> requiredSkills) { this.requiredSkills = requiredSkills; }

    public String getDeadline() { return deadline; }
    public void setDeadline(String deadline) { this.deadline = deadline; }
}
