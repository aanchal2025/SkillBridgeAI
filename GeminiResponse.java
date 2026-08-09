package com.skillbridge.backend.dto;

import java.util.List;

public class GeminiResponse {

    private List<Content> candidates;

    public List<Content> getCandidates() {
        return candidates;
    }

    public void setCandidates(List<Content> candidates) {
        this.candidates = candidates;
    }

    public static class Content {

        private ResponseContent content;

        public ResponseContent getContent() {
            return content;
        }

        public void setContent(ResponseContent content) {
            this.content = content;
        }
    }

    public static class ResponseContent {

        private List<Part> parts;

        public List<Part> getParts() {
            return parts;
        }

        public void setParts(List<Part> parts) {
            this.parts = parts;
        }
    }

    public static class Part {

        private String text;

        public String getText() {
            return text;
        }

        public void setText(String text) {
            this.text = text;
        }
    }
}
