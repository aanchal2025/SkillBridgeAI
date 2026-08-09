package com.skillbridge.backend.ai;

import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Component
public class ResumeAnalyzer {

    private static final List<String> REQUIRED_SKILLS = Arrays.asList(
            "java",
            "spring",
            "spring boot",
            "mysql",
            "html",
            "css",
            "javascript",
            "react",
            "git",
            "github"
    );

    public int calculateScore(String text) {

        text = text.toLowerCase();

        int found = 0;

        for (String skill : REQUIRED_SKILLS) {
            if (text.contains(skill)) {
                found++;
            }
        }

        return (found * 100) / REQUIRED_SKILLS.size();
    }

    public List<String> findSkills(String text) {

        text = text.toLowerCase();

        List<String> skills = new ArrayList<>();

        for (String skill : REQUIRED_SKILLS) {
            if (text.contains(skill)) {
                skills.add(skill);
            }
        }

        return skills;
    }

    public List<String> missingSkills(String text) {

        text = text.toLowerCase();

        List<String> missing = new ArrayList<>();

        for (String skill : REQUIRED_SKILLS) {
            if (!text.contains(skill)) {
                missing.add(skill);
            }
        }

        return missing;
    }

    public List<String> suggestions(String text) {

        List<String> suggestions = new ArrayList<>();

        int score = calculateScore(text);

        if (score < 50) {
            suggestions.add("Add more technical skills.");
        }

        if (!text.toLowerCase().contains("project")) {
            suggestions.add("Include academic or personal projects.");
        }

        if (!text.toLowerCase().contains("experience")) {
            suggestions.add("Add internship or work experience if available.");
        }

        if (!text.toLowerCase().contains("education")) {
            suggestions.add("Mention your education section.");
        }

        return suggestions;
    }
}