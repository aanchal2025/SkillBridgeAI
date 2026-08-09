package com.skillbridge.backend.controller;

import com.skillbridge.backend.dto.JobMatchRequest;
import com.skillbridge.backend.dto.JobMatchResponse;
import com.skillbridge.backend.entity.Resume;
import com.skillbridge.backend.repository.ResumeRepository;
import com.skillbridge.backend.service.GeminiService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/api/jobs")
public class JobMatchController {

    private final ResumeRepository resumeRepository;
    private final GeminiService geminiService;

    public JobMatchController(ResumeRepository resumeRepository,
                              GeminiService geminiService) {

        this.resumeRepository = resumeRepository;
        this.geminiService = geminiService;
    }

    @PostMapping("/match")
    public ResponseEntity<?> matchJob(
            @RequestBody JobMatchRequest request,
            Authentication authentication) {

        System.out.println("===== JOB MATCH API CALLED =====");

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

        if (request.getJobDescription() == null ||
                request.getJobDescription().isBlank()) {

            return ResponseEntity.badRequest()
                    .body("Job description is required.");

        }

        try {

            JobMatchResponse response =
                    geminiService.matchJob(
                            resume.getExtractedText(),
                            request.getJobDescription());

            return ResponseEntity.ok(response);

        } catch (Exception e) {

            return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE)
                    .body("AI service is busy. Please try again later.");

        }
    }
}