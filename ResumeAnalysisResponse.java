package com.skillbridge.backend.dto;

import java.util.List;

public class ResumeAnalysisResponse {

    private Integer score;
    private List<String> skills;
    private List<String> missingSkills;
    private List<String> suggestions;

    public ResumeAnalysisResponse() {
    }

    public ResumeAnalysisResponse(Integer score,
                                  List<String> skills,
                                  List<String> missingSkills,
                                  List<String> suggestions) {
        this.score = score;
        this.skills = skills;
        this.missingSkills = missingSkills;
        this.suggestions = suggestions;
    }

    public Integer getScore() {
        return score;
    }

    public void setScore(Integer score) {
        this.score = score;
    }

    public List<String> getSkills() {
        return skills;
    }

    public void setSkills(List<String> skills) {
        this.skills = skills;
    }

    public List<String> getMissingSkills() {
        return missingSkills;
    }

    public void setMissingSkills(List<String> missingSkills) {
        this.missingSkills = missingSkills;
    }

    public List<String> getSuggestions() {
        return suggestions;
    }

    public void setSuggestions(List<String> suggestions) {
        this.suggestions = suggestions;
    }
}
