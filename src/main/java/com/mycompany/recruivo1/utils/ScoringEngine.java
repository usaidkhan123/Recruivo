package com.mycompany.recruivo1.utils;

import com.mycompany.recruivo1.models.Applicant;
import com.mycompany.recruivo1.models.JobPosting;

/**
 * Utility class for scoring applicants against job postings.
 */
public class ScoringEngine {

    /**
     * Calculates the match score for an applicant against a job posting.
     */
    public static double score(Applicant a, JobPosting job) {
        if (job == null) return 0;
        return job.calculateMatchScore(a);
    }
}
