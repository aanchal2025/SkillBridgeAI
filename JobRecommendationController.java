package com.skillbridge.backend.controller;

import com.skillbridge.backend.dto.JobRecommendationResponse;
import com.skillbridge.backend.entity.Resume;
import com.skillbridge.backend.repository.ResumeRepository;
import com.skillbridge.backend.service.GeminiService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Optional;

@RestController
@RequestMapping("/api/jobs")
public class JobRecommendationController {

    private final ResumeRepository resumeRepository;
    private final GeminiService geminiService;

    public JobRecommendationController(
            ResumeRepository resumeRepository,
            GeminiService geminiService) {

        this.resumeRepository = resumeRepository;
        this.geminiService = geminiService;
    }

    @GetMapping("/recommend")
    public ResponseEntity<?> recommendJobs(Authentication authentication) {
        System.out.println("===== JOB RECOMMENDATION API CALLED =====");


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

        try {
        JobRecommendationResponse response =
                geminiService.recommendJobs(resume.getExtractedText());

            return ResponseEntity.ok(response);

        } catch (Exception e) {

            return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE)
                .body("AI service is busy. Please try again later.");
        }

    }
}
