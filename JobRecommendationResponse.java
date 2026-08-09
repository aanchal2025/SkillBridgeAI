package com.skillbridge.backend.dto;

import java.util.List;

public class JobRecommendationResponse {

    private List<JobRecommendation> recommendedJobs;

    public JobRecommendationResponse() {
    }

    public JobRecommendationResponse(List<JobRecommendation> recommendedJobs) {
        this.recommendedJobs = recommendedJobs;
    }

    public List<JobRecommendation> getRecommendedJobs() {
        return recommendedJobs;
    }

    public void setRecommendedJobs(List<JobRecommendation> recommendedJobs) {
        this.recommendedJobs = recommendedJobs;
    }
}