package com.skillbridge.backend.dto;

public class JobRecommendation {

    private String jobTitle;
    private int matchPercentage;

    public JobRecommendation() {
    }

    public JobRecommendation(String jobTitle, int matchPercentage) {
        this.jobTitle = jobTitle;
        this.matchPercentage = matchPercentage;
    }

    public String getJobTitle() {
        return jobTitle;
    }

    public void setJobTitle(String jobTitle) {
        this.jobTitle = jobTitle;
    }

    public int getMatchPercentage() {
        return matchPercentage;
    }

    public void setMatchPercentage(int matchPercentage) {
        this.matchPercentage = matchPercentage;
    }
}