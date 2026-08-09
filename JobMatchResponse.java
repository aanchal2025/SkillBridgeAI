package com.skillbridge.backend.dto;

import java.util.List;

public class JobMatchResponse {

    private int matchPercentage;
    private List<String> matchedSkills;
    private List<String> missingSkills;
    private String recommendation;

    public JobMatchResponse() {
    }

    public JobMatchResponse(int matchPercentage,
                            List<String> matchedSkills,
                            List<String> missingSkills,
                            String recommendation) {
        this.matchPercentage = matchPercentage;
        this.matchedSkills = matchedSkills;
        this.missingSkills = missingSkills;
        this.recommendation = recommendation;
    }

    public int getMatchPercentage() {
        return matchPercentage;
    }

    public void setMatchPercentage(int matchPercentage) {
        this.matchPercentage = matchPercentage;
    }

    public List<String> getMatchedSkills() {
        return matchedSkills;
    }

    public void setMatchedSkills(List<String> matchedSkills) {
        this.matchedSkills = matchedSkills;
    }

    public List<String> getMissingSkills() {
        return missingSkills;
    }

    public void setMissingSkills(List<String> missingSkills) {
        this.missingSkills = missingSkills;
    }

    public String getRecommendation() {
        return recommendation;
    }

    public void setRecommendation(String recommendation) {
        this.recommendation = recommendation;
    }
}
