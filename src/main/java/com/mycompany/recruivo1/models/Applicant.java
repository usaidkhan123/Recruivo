package com.mycompany.recruivo1.models;

import java.io.Serializable;
import java.util.List;

/**
 * Class representing an applicant.
 */
public class Applicant extends Person implements Serializable {
    private List<String> skills;
    private String education;
    private String appliedJobTitle;
    private String stage; // "Applied", "Shortlisted", "Interviewed", "Hired"
    private double score;

    public Applicant(String name, String email, String phone, List<String> skills, String education, String appliedJobTitle) {
        super(name, email, phone);
        this.skills = skills;
        this.education = education;
        this.appliedJobTitle = appliedJobTitle;
        this.stage = "Applied";
        this.score = 0;
    }

    public List<String> getSkills() { return skills; }
    public void setSkills(List<String> skills) { this.skills = skills; }

    public String getEducation() { return education; }
    public void setEducation(String education) { this.education = education; }

    public String getAppliedJobTitle() { return appliedJobTitle; }
    public void setAppliedJobTitle(String appliedJobTitle) { this.appliedJobTitle = appliedJobTitle; }

    public String getStage() { return stage; }
    public void setStage(String stage) { this.stage = stage; }

    public double getScore() { return score; }
    public void setScore(double score) { this.score = score; }
}
