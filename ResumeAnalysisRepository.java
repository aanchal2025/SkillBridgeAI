package com.skillbridge.backend.repository;

import com.skillbridge.backend.entity.Resume;
import com.skillbridge.backend.entity.ResumeAnalysis;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ResumeAnalysisRepository extends JpaRepository<ResumeAnalysis, Long> {

    List<ResumeAnalysis> findByResume(Resume resume);

    Optional<ResumeAnalysis> findTopByResumeOrderByCreatedAtDesc(Resume resume);

    long countByResume(Resume resume);
}
