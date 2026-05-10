package com.iams.dto;

import jakarta.validation.constraints.NotBlank;

public class AiAdviceRequest {
    @NotBlank
    private String prompt;

    public String getPrompt() { return prompt; }
    public void setPrompt(String prompt) { this.prompt = prompt; }
}
