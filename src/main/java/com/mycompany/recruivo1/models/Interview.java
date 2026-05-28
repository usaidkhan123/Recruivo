package com.mycompany.recruivo1.models;

import java.io.Serializable;

/**
 * Class representing a scheduled interview.
 */
public class Interview implements Serializable {
    private String applicantName;
    private String jobTitle;
    private String date;
    private String time;
    private String interviewerName;

    public Interview(String applicantName, String jobTitle, String date, String time, String interviewerName) {
        this.applicantName = applicantName;
        this.jobTitle = jobTitle;
        this.date = date;
        this.time = time;
        this.interviewerName = interviewerName;
    }

    public boolean conflictsWith(Interview other) {
        return this.interviewerName.equals(other.interviewerName)
                && this.date.equals(other.date)
                && this.time.equals(other.time);
    }

    public String getApplicantName() { return applicantName; }
    public void setApplicantName(String applicantName) { this.applicantName = applicantName; }

    public String getJobTitle() { return jobTitle; }
    public void setJobTitle(String jobTitle) { this.jobTitle = jobTitle; }

    public String getDate() { return date; }
    public void setDate(String date) { this.date = date; }

    public String getTime() { return time; }
    public void setTime(String time) { this.time = time; }

    public String getInterviewerName() { return interviewerName; }
    public void setInterviewerName(String interviewerName) { this.interviewerName = interviewerName; }
}
