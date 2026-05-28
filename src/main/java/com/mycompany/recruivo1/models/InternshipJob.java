package com.mycompany.recruivo1.models;

import java.util.List;

/**
 * Class representing an internship job.
 */
public class InternshipJob extends JobPosting {
    private String duration;

    public InternshipJob(String title, List<String> requiredSkills, String deadline, String duration) {
        super(title, requiredSkills, deadline);
        this.duration = duration;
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

    public String getDuration() { return duration; }
    public void setDuration(String duration) { this.duration = duration; }
}
