package com.skillbridge.backend.repository;

import com.skillbridge.backend.entity.Resume;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ResumeRepository extends JpaRepository<Resume, Long> {

    Optional<Resume> findTopByUploadedByOrderByIdDesc(String uploadedBy);
}
