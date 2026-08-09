package com.skillbridge.backend.controller;

import com.skillbridge.backend.ai.JobMatcher;
import com.skillbridge.backend.dto.JobMatchRequest;
import com.skillbridge.backend.dto.JobMatchResponse;
import com.skillbridge.backend.dto.ResumeAnalysisResponse;
import com.skillbridge.backend.dto.ResumeResponse;
import com.skillbridge.backend.entity.Resume;
import com.skillbridge.backend.repository.ResumeRepository;
import com.skillbridge.backend.service.GeminiService;
import com.skillbridge.backend.service.ResumeService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import com.skillbridge.backend.entity.ResumeAnalysis;
import com.skillbridge.backend.service.ResumeAnalysisService;

import com.skillbridge.backend.dto.ResumeImprovementResponse;

import java.util.Optional;

@RestController
@RequestMapping("/api/resume")
public class ResumeController {

    private final ResumeService resumeService;
    private final ResumeRepository resumeRepository;
    private final JobMatcher jobMatcher;
    private final GeminiService geminiService;
    private final ResumeAnalysisService resumeAnalysisService;


   public ResumeController(
        ResumeService resumeService,
        ResumeRepository resumeRepository,
        JobMatcher jobMatcher,
        GeminiService geminiService,
        ResumeAnalysisService resumeAnalysisService) {

    this.resumeService = resumeService;
    this.resumeRepository = resumeRepository;
    this.jobMatcher = jobMatcher;
    this.geminiService = geminiService;
    this.resumeAnalysisService = resumeAnalysisService;
}

    @PostMapping("/upload")
    public ResumeResponse uploadResume(
            @RequestParam("file") MultipartFile file,
            Authentication authentication) {

        if (authentication == null) {
            throw new RuntimeException("Authentication is NULL");
        }

        return resumeService.uploadResume(file, authentication.getName());
    }

    @PostMapping("/job-match")
    public JobMatchResponse matchJob(
            @RequestBody JobMatchRequest request,
            Authentication authentication) {

        if (authentication == null) {
            throw new RuntimeException("Authentication is NULL");
        }

        String email = authentication.getName();

        Resume resume = resumeRepository
                .findTopByUploadedByOrderByIdDesc(email)
                .orElseThrow(() -> new RuntimeException("No resume found"));

        return jobMatcher.match(
                resume.getExtractedText(),
                request.getJobDescription());
    }

    @PostMapping("/ai-analysis")
    public ResponseEntity<?> analyzeResume(Authentication authentication) {

        System.out.println("===== AI ANALYSIS API CALLED =====");

        if (authentication == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body("Authentication is NULL");
        }

        String email = authentication.getName();

        Optional<Resume> resumeOpt =
                resumeRepository.findTopByUploadedByOrderByIdDesc(email);

        if (resumeOpt.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Please upload a resume first.");
        }

        Resume resume = resumeOpt.get();

        if (resume.getExtractedText() == null ||
                resume.getExtractedText().isBlank()) {

            return ResponseEntity.badRequest()
                    .body("Resume text is empty.");
        }

        ResumeAnalysisResponse response =
        geminiService.analyzeResume(resume.getExtractedText());

        ResumeAnalysis analysis = new ResumeAnalysis();

        analysis.setResume(resume);

        analysis.setAtsScore(response.getScore());

        analysis.setStrengths(
            String.join(", ", response.getSkills()));

        analysis.setWeaknesses("");

        analysis.setMissingSkills(
           String.join(", ", response.getMissingSkills()));

        analysis.setSuggestions(
           String.join(", ", response.getSuggestions()));

        System.out.println("===== SAVING ANALYSIS =====");
        System.out.println("ATS Score = " + analysis.getAtsScore());

        resumeAnalysisService.saveAnalysis(analysis);

        System.out.println("===== ANALYSIS SAVED SUCCESSFULLY =====");

        return ResponseEntity.ok(response);
    }

    @PostMapping("/improve")
    public ResponseEntity<?> improveResume(Authentication authentication) {

    if (authentication == null) {
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                .body("Unauthorized");
    }

    String email = authentication.getName();

    Optional<Resume> resumeOpt =
            resumeRepository.findTopByUploadedByOrderByIdDesc(email);

    if (resumeOpt.isEmpty()) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body("Please upload a resume first.");
    }

    Resume resume = resumeOpt.get();

    if (resume.getExtractedText() == null ||
            resume.getExtractedText().isBlank()) {

        return ResponseEntity.badRequest()
                .body("Resume text is empty.");
    }

    ResumeImprovementResponse response =
            geminiService.improveResume(resume.getExtractedText());

    return ResponseEntity.ok(response);
}
    
    @PostMapping("/skill-gap")
    public ResponseEntity<?> analyzeSkillGap(Authentication authentication) {

    System.out.println("===== SKILL GAP API CALLED =====");

    if (authentication == null) {
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                .body("Unauthorized");
    }

    String email = authentication.getName();

    Optional<Resume> resumeOpt =
            resumeRepository.findTopByUploadedByOrderByIdDesc(email);

    if (resumeOpt.isEmpty()) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body("Please upload a resume first.");
    }

    Resume resume = resumeOpt.get();

    if (resume.getExtractedText() == null ||
            resume.getExtractedText().isBlank()) {

        return ResponseEntity.badRequest()
                .body("Resume text is empty.");
    }

    return ResponseEntity.ok(
            geminiService.analyzeSkillGap(
                    resume.getExtractedText()));
}

}