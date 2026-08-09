package com.skillbridge.backend.dto;

public class ResumeImprovementResponse {

    private String improvedResume;

    public ResumeImprovementResponse() {
    }

    public ResumeImprovementResponse(String improvedResume) {
        this.improvedResume = improvedResume;
    }

    public String getImprovedResume() {
        return improvedResume;
    }

    public void setImprovedResume(String improvedResume) {
        this.improvedResume = improvedResume;
    }
}
