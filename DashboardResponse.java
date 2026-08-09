package com.skillbridge.backend.dto;

import java.time.LocalDateTime;

public class DashboardResponse {

    private String username;
    private boolean resumeUploaded;
    private Integer atsScore;
    private LocalDateTime recentAnalysis;
    private Long totalAnalyses;

    public DashboardResponse() {
    }

    public DashboardResponse(String username,
                             boolean resumeUploaded,
                             Integer atsScore,
                             LocalDateTime recentAnalysis,
                             Long totalAnalyses) {
        this.username = username;
        this.resumeUploaded = resumeUploaded;
        this.atsScore = atsScore;
        this.recentAnalysis = recentAnalysis;
        this.totalAnalyses = totalAnalyses;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public boolean isResumeUploaded() {
        return resumeUploaded;
    }

    public void setResumeUploaded(boolean resumeUploaded) {
        this.resumeUploaded = resumeUploaded;
    }

    public Integer getAtsScore() {
        return atsScore;
    }

    public void setAtsScore(Integer atsScore) {
        this.atsScore = atsScore;
    }

    public LocalDateTime getRecentAnalysis() {
        return recentAnalysis;
    }

    public void setRecentAnalysis(LocalDateTime recentAnalysis) {
        this.recentAnalysis = recentAnalysis;
    }

    public Long getTotalAnalyses() {
        return totalAnalyses;
    }

    public void setTotalAnalyses(Long totalAnalyses) {
        this.totalAnalyses = totalAnalyses;
    }
}
