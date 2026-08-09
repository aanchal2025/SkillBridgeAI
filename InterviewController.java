package com.skillbridge.backend.controller;

import com.skillbridge.backend.dto.InterviewQuestionResponse;
import com.skillbridge.backend.entity.Resume;
import com.skillbridge.backend.repository.ResumeRepository;
import com.skillbridge.backend.service.GeminiService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/api/interview")
public class InterviewController {

    private final ResumeRepository resumeRepository;
    private final GeminiService geminiService;

    public InterviewController(ResumeRepository resumeRepository,
                               GeminiService geminiService) {
        this.resumeRepository = resumeRepository;
        this.geminiService = geminiService;
    }

    @PostMapping("/questions")
    public ResponseEntity<?> generateQuestions(Authentication authentication) {

        System.out.println("===== INTERVIEW QUESTION API CALLED =====");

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

        InterviewQuestionResponse response =
                geminiService.generateInterviewQuestions(
                        resume.getExtractedText());

        return ResponseEntity.ok(response);
    }
}
