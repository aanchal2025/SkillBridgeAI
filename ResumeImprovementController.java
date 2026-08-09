package com.skillbridge.backend.controller;


import com.skillbridge.backend.dto.ResumeImprovementResponse;
import com.skillbridge.backend.entity.Resume;
import com.skillbridge.backend.repository.ResumeRepository;
import com.skillbridge.backend.service.GeminiService;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;


import java.util.Optional;



@RestController
@RequestMapping("/api/resume-improvement")
public class ResumeImprovementController {



    private final ResumeRepository resumeRepository;

    private final GeminiService geminiService;



    public ResumeImprovementController(
            ResumeRepository resumeRepository,
            GeminiService geminiService) {


        this.resumeRepository = resumeRepository;

        this.geminiService = geminiService;

    }






    @PostMapping("/improve")
    public ResponseEntity<?> improveResume(
            Authentication authentication) {



        System.out.println("===== RESUME IMPROVEMENT API CALLED =====");



        if(authentication == null){


            return ResponseEntity
                    .status(HttpStatus.UNAUTHORIZED)
                    .body("Unauthorized");


        }





        String email = authentication.getName();





        Optional<Resume> resumeOpt =

                resumeRepository
                .findTopByUploadedByOrderByIdDesc(email);





        if(resumeOpt.isEmpty()){


            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body("Please upload a resume first.");

        }





        Resume resume = resumeOpt.get();





        if(resume.getExtractedText()==null ||
           resume.getExtractedText().isBlank()){


            return ResponseEntity
                    .badRequest()
                    .body("Resume content is empty.");

        }







        try {



             ResumeImprovementResponse response =

                geminiService.improveResume(
                resume.getExtractedText()
            );


            return ResponseEntity.ok(response);



        }



        catch(Exception e){


            e.printStackTrace();



            return ResponseEntity
                    .status(HttpStatus.SERVICE_UNAVAILABLE)
                    .body(
                    "AI service unavailable. Try again later."
                    );


        }



    }

}