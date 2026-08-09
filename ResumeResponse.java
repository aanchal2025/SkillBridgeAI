package com.skillbridge.backend.dto;

public class ResumeResponse {

    private String message;
    private String fileName;
    private ResumeAnalysisResponse analysis;

    public ResumeResponse() {
    }

    public ResumeResponse(String message,
                          String fileName,
                          ResumeAnalysisResponse analysis) {
        this.message = message;
        this.fileName = fileName;
        this.analysis = analysis;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getFileName() {
        return fileName;
    }

    public void setFileName(String fileName) {
        this.fileName = fileName;
    }

    public ResumeAnalysisResponse getAnalysis() {
        return analysis;
    }

    public void setAnalysis(ResumeAnalysisResponse analysis) {
        this.analysis = analysis;
    }
}