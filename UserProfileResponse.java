package com.skillbridge.backend.dto;

public class UserProfileResponse {

    

    private String fullName;
    private String email;
    private String role;
    private String phone;
    private String bio;
    private String university;
    private String degree;
    private String cgpa;
    private String graduationYear;
    private String skills;
    private String githubUrl;
    private String linkedinUrl;

    private Integer profileCompletion;


    public UserProfileResponse() {
    }

    public UserProfileResponse(String fullName, String email, String role) {
        this.fullName = fullName;
        this.email = email;
        this.role = role;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public String getPhone() {
        return phone;
    } 

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getBio() {
        return bio;
    }

    public void setBio(String bio) {
        this.bio = bio;
    }

    public String getUniversity() {
        return university;
    }

    public void setUniversity(String university) {
        this.university = university;
    }

    public String getDegree() {
        return degree;
    }

    public void setDegree(String degree) {
        this.degree = degree;
    }

    public String getCgpa() {
         return cgpa;
    } 

    public void setCgpa(String cgpa) {
         this.cgpa = cgpa;
    }

    public String getGraduationYear() {
       return graduationYear;
    }

    public void setGraduationYear(String graduationYear) {
       this.graduationYear = graduationYear;
   }

    public String getSkills() {
        return skills;
    }

    public void setSkills(String skills) {
        this.skills = skills;
    }

    public Integer getProfileCompletion() {
        return profileCompletion;
    }

    public void setProfileCompletion(Integer profileCompletion) {
         this.profileCompletion = profileCompletion;
    }

    public String getGithubUrl() {
        return githubUrl;
    }

    public void setGithubUrl(String githubUrl) {
        this.githubUrl = githubUrl;
    }

    public String getLinkedinUrl() {
        return linkedinUrl;
    }

    public void setLinkedinUrl(String linkedinUrl) {
        this.linkedinUrl = linkedinUrl;
    }
}