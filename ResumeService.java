package com.skillbridge.backend.service;

import com.skillbridge.backend.dto.ResumeResponse;
import org.springframework.web.multipart.MultipartFile;

public interface ResumeService {

    ResumeResponse uploadResume(
            MultipartFile file,
            String email
    );
}
