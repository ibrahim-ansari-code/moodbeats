package com.moodbeats.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class MoodAnalysisRequest {

    @NotBlank(message = "Mood description is required")
    @Size(min = 5, max = 1000, message = "Mood description must be between 5 and 1000 characters")
    private String moodDescription;

    @Size(max = 100, message = "Context cannot exceed 100 characters")
    private String context;

    private Boolean includeExplicitContent = false; // not using this yet

    private Integer maxRecommendations = 10; // probably change this later

    public MoodAnalysisRequest() {}

    public MoodAnalysisRequest(String moodDescription, String context, Boolean includeExplicitContent, Integer maxRecommendations) {
        this.moodDescription = moodDescription;
        this.context = context;
        this.includeExplicitContent = includeExplicitContent;
        this.maxRecommendations = maxRecommendations;
    }

    public String getMoodDescription() { 
		return moodDescription; 
	}
    public void setMoodDescription(String moodDescription) { 
		this.moodDescription = moodDescription; 
	}
    
    public String getContext() { return context; }
    public void setContext(String context) { this.context = context; }
    
    public Boolean getIncludeExplicitContent() { return includeExplicitContent; }
    public void setIncludeExplicitContent(Boolean includeExplicitContent) { this.includeExplicitContent = includeExplicitContent; }
    
    public Integer getMaxRecommendations() { return maxRecommendations; }
    public void setMaxRecommendations(Integer maxRecommendations) { this.maxRecommendations = maxRecommendations; }
}
