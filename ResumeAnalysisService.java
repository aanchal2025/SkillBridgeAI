package com.skillbridge.backend.service;

import com.skillbridge.backend.entity.Resume;
import com.skillbridge.backend.entity.ResumeAnalysis;

import java.util.List;

public interface ResumeAnalysisService {

    ResumeAnalysis saveAnalysis(ResumeAnalysis analysis);

    List<ResumeAnalysis> getAllAnalyses(Resume resume);

    ResumeAnalysis getLatestAnalysis(Resume resume);
}
