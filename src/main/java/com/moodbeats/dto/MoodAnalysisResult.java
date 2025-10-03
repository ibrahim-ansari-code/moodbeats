package com.moodbeats.dto;

import java.time.LocalDateTime;
import java.util.List;

public class MoodAnalysisResult {

    private Long id;
    private String moodDescription;
    private List<String> primaryEmotions;
    private Integer energyLevel;
    private Integer arousalLevel;
    private Integer valence;
    private String moodSummary;
    private List<String> recommendedGenres;
    private List<MoodRecommendation> recommendations;
    private LocalDateTime createdAt;
    private String analysisInsight;
    
    public MoodAnalysisResult() {}
    
    public MoodAnalysisResult(Long id, String moodDescription, List<String> primaryEmotions, 
                             Integer energyLevel, Integer arousalLevel, Integer valence,
                             String moodSummary, List<String> recommendedGenres,
                             List<MoodRecommendation> recommendations, LocalDateTime createdAt,
                             String analysisInsight) {
        this.id = id;
        this.moodDescription = moodDescription;
        this.primaryEmotions = primaryEmotions;
        this.energyLevel = energyLevel;
        this.arousalLevel = arousalLevel;
        this.valence = valence;
        this.moodSummary = moodSummary;
        this.recommendedGenres = recommendedGenres;
        this.recommendations = recommendations;
        this.createdAt = createdAt;
        this.analysisInsight = analysisInsight;
    }
    
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public String getMoodDescription() { return moodDescription; }
    public void setMoodDescription(String moodDescription) { this.moodDescription = moodDescription; }
    
    public List<String> getPrimaryEmotions() { return primaryEmotions; }
    public void setPrimaryEmotions(List<String> primaryEmotions) { this.primaryEmotions = primaryEmotions; }
    
    public Integer getEnergyLevel() { return energyLevel; }
    public void setEnergyLevel(Integer energyLevel) { this.energyLevel = energyLevel; }
    
    public Integer getArousalLevel() { return arousalLevel; }
    public void setArousalLevel(Integer arousalLevel) { this.arousalLevel = arousalLevel; }
    
    public Integer getValence() { return valence; }
    public void setValence(Integer valence) { this.valence = valence; }
    
    public String getMoodSummary() { return moodSummary; }
    public void setMoodSummary(String moodSummary) { this.moodSummary = moodSummary; }
    
    public List<String> getRecommendedGenres() { return recommendedGenres; }
    public void setRecommendedGenres(List<String> recommendedGenres) { this.recommendedGenres = recommendedGenres; }
    
    public List<MoodRecommendation> getRecommendations() { return recommendations; }
    public void setRecommendations(List<MoodRecommendation> recommendations) { this.recommendations = recommendations; }
    
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
    
    public String getAnalysisInsight() { return analysisInsight; }
    public void setAnalysisInsight(String analysisInsight) { this.analysisInsight = analysisInsight; }
    
    public static MoodAnalysisResultBuilder builder() {
        return new MoodAnalysisResultBuilder();
    }
    
    public static class MoodAnalysisResultBuilder {
        private MoodAnalysisResult result = new MoodAnalysisResult();
        
        public MoodAnalysisResultBuilder id(Long id) { result.id = id; return this; }
        public MoodAnalysisResultBuilder moodDescription(String moodDescription) { result.moodDescription = moodDescription; return this; }
        public MoodAnalysisResultBuilder primaryEmotions(List<String> primaryEmotions) { result.primaryEmotions = primaryEmotions; return this; }
        public MoodAnalysisResultBuilder energyLevel(Integer energyLevel) { result.energyLevel = energyLevel; return this; }
        public MoodAnalysisResultBuilder arousalLevel(Integer arousalLevel) { result.arousalLevel = arousalLevel; return this; }
        public MoodAnalysisResultBuilder valence(Integer valence) { result.valence = valence; return this; }
        public MoodAnalysisResultBuilder moodSummary(String moodSummary) { result.moodSummary = moodSummary; return this; }
        public MoodAnalysisResultBuilder recommendedGenres(List<String> recommendedGenres) { result.recommendedGenres = recommendedGenres; return this; }
        public MoodAnalysisResultBuilder recommendations(List<MoodRecommendation> recommendations) { result.recommendations = recommendations; return this; }
        public MoodAnalysisResultBuilder createdAt(LocalDateTime createdAt) { result.createdAt = createdAt; return this; }
        public MoodAnalysisResultBuilder analysisInsight(String analysisInsight) { result.analysisInsight = analysisInsight; return this; }
        
        public MoodAnalysisResult build() { return result; }
    }

    public static class MoodRecommendation {
        private Long songId;
        private String title;
        private String artist;
        private String genre;
        private Double matchScore;
        private String matchReason;
        private String previewUrl;
        private String formattedDuration;
        
        public MoodRecommendation() {}
        
        public MoodRecommendation(Long songId, String title, String artist, String genre,
                                Double matchScore, String matchReason, String previewUrl, String formattedDuration) {
            this.songId = songId;
            this.title = title;
            this.artist = artist;
            this.genre = genre;
            this.matchScore = matchScore;
            this.matchReason = matchReason;
            this.previewUrl = previewUrl;
            this.formattedDuration = formattedDuration;
        }
        
        // getters/setters
        public Long getSongId() { return songId; }
        public void setSongId(Long songId) { this.songId = songId; }
        
        public String getTitle() { return title; }
        public void setTitle(String title) { this.title = title; }
        
        public String getArtist() { return artist; }
        public void setArtist(String artist) { this.artist = artist; }
        
        public String getGenre() { return genre; }
        public void setGenre(String genre) { this.genre = genre; }
        
        public Double getMatchScore() { return matchScore; }
        public void setMatchScore(Double matchScore) { this.matchScore = matchScore; }
        
        public String getMatchReason() { return matchReason; }
        public void setMatchReason(String matchReason) { this.matchReason = matchReason; }
        
        public String getPreviewUrl() { return previewUrl; }
        public void setPreviewUrl(String previewUrl) { this.previewUrl = previewUrl; }
        
        public String getFormattedDuration() { return formattedDuration; }
        public void setFormattedDuration(String formattedDuration) { this.formattedDuration = formattedDuration; }
    }
}
