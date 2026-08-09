package com.skillbridge.backend.service;

import com.skillbridge.backend.dto.JobRecommendationResponse;
import com.skillbridge.backend.dto.ResumeAnalysisResponse;
import com.skillbridge.backend.dto.ResumeImprovementResponse;
import com.skillbridge.backend.dto.InterviewQuestionResponse;
import com.skillbridge.backend.dto.JobMatchResponse;
import com.skillbridge.backend.dto.SkillGapResponse;


public interface GeminiService {

    ResumeAnalysisResponse analyzeResume(String resumeText);

    JobRecommendationResponse recommendJobs(String resumeText);

    ResumeImprovementResponse improveResume(String resumeText);

    InterviewQuestionResponse generateInterviewQuestions(String resumeText);

    SkillGapResponse analyzeSkillGap(String resumeText);

    JobMatchResponse matchJob(String resumeText, String jobDescription);
}