package com.skillbridge.backend.dto;

import java.util.List;

public class SkillGapResponse {

    private List<String> currentSkills;
    private List<String> missingSkills;
    private List<String> prioritySkills;
    private String estimatedLearningTime;

    public SkillGapResponse() {
    }

    public SkillGapResponse(List<String> currentSkills,
                            List<String> missingSkills,
                            List<String> prioritySkills,
                            String estimatedLearningTime) {
        this.currentSkills = currentSkills;
        this.missingSkills = missingSkills;
        this.prioritySkills = prioritySkills;
        this.estimatedLearningTime = estimatedLearningTime;
    }

    public List<String> getCurrentSkills() {
        return currentSkills;
    }

    public void setCurrentSkills(List<String> currentSkills) {
        this.currentSkills = currentSkills;
    }

    public List<String> getMissingSkills() {
        return missingSkills;
    }

    public void setMissingSkills(List<String> missingSkills) {
        this.missingSkills = missingSkills;
    }

    public List<String> getPrioritySkills() {
        return prioritySkills;
    }

    public void setPrioritySkills(List<String> prioritySkills) {
        this.prioritySkills = prioritySkills;
    }

    public String getEstimatedLearningTime() {
        return estimatedLearningTime;
    }

    public void setEstimatedLearningTime(String estimatedLearningTime) {
        this.estimatedLearningTime = estimatedLearningTime;
    }
}