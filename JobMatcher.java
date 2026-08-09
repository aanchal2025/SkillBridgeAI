package com.skillbridge.backend.ai;

import com.skillbridge.backend.dto.JobMatchResponse;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Component
public class JobMatcher {

    private static final List<String> SKILLS = Arrays.asList(
            "java",
            "spring",
            "spring boot",
            "mysql",
            "html",
            "css",
            "javascript",
            "react",
            "git",
            "github",
            "docker",
            "aws"
    );

    public JobMatchResponse match(String resumeText, String jobDescription) {

        resumeText = resumeText.toLowerCase();
        jobDescription = jobDescription.toLowerCase();

        List<String> matchedSkills = new ArrayList<>();
        List<String> missingSkills = new ArrayList<>();

        int required = 0;
        int matched = 0;

        for (String skill : SKILLS) {

            if (jobDescription.contains(skill)) {

                required++;

                if (resumeText.contains(skill)) {
                    matched++;
                    matchedSkills.add(skill);
                } else {
                    missingSkills.add(skill);
                }
            }
        }

        int percentage = required == 0 ? 100 : (matched * 100) / required;

        String recommendation;

        if (percentage >= 80) {
            recommendation = "Excellent match for this job.";
        } else if (percentage >= 60) {
            recommendation = "Good match. Learn the missing skills.";
        } else {
            recommendation = "Resume needs improvement for this role.";
        }

        return new JobMatchResponse(
                percentage,
                matchedSkills,
                missingSkills,
                recommendation
        );
    }
}