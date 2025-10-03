package com.moodbeats.controller;

import com.moodbeats.dto.MoodAnalysisRequest;
import com.moodbeats.dto.MoodAnalysisResult;
import com.moodbeats.service.MoodAnalysisService;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/mood")
public class MoodBeatsController {

    private static final Logger logger = LoggerFactory.getLogger(MoodBeatsController.class);
    // private static final Logger log = LoggerFactory.getLogger(MoodBeatsController.class);

    private final MoodAnalysisService service;
    
    public MoodBeatsController(MoodAnalysisService moodAnalysisService) {
        this.service = moodAnalysisService;
    }

    @GetMapping("/health")
    public ResponseEntity<Map<String, String>> health() {
        Map<String, String> response = new HashMap<>();
        response.put("service", "MoodBeats API");
        response.put("version", "1.0.0");
        response.put("status", "UP");
        // System.out.println("Health check called");
        return ResponseEntity.ok(response);
    }

    @GetMapping("/demo")
    public ResponseEntity<Map<String, Object>> demo() {
        Map<String, Object> info = new HashMap<>();
        info.put("message", "Welcome to MoodBeats!");
        info.put("description", "Translate your feelings into the perfect soundtrack");
        
        // TODO maybe add more later
        String[] features = {
            "AI-powered emotional analysis",
            "Personalized music recommendations",
            "Natural language mood descriptions",
            "Genre discovery based on feelings"
        };
        info.put("features", Arrays.asList(features));
        
        // example moods
        String[] examples = {
            "I'm feeling nostalgic about my college days but also excited about my future",
            "Stressed about work but trying to stay positive",
            "It's raining outside and I feel contemplative and cozy",
            "Just had an amazing workout and I'm energized",
            "Feeling lonely but hopeful that things will get better"
        };
        info.put("example_moods", Arrays.asList(examples));
        
        return ResponseEntity.ok(info);
    }

    @PostMapping("/analyze")
    public ResponseEntity<MoodAnalysisResult> analyzeMood(@Valid @RequestBody MoodAnalysisRequest req) {
        logger.info("Got request: " + req.getMoodDescription());
        
        MoodAnalysisResult result = null;
        try {
            result = service.analyzeMood(req);
            logger.debug("Analysis complete");
        } catch (Exception ex) {
            logger.error("something went wrong: " + ex.getMessage());
            // should handle this better but whatever for now
            throw new RuntimeException("failed: " + ex.getMessage());
        }
        
        return ResponseEntity.ok(result);
    }
}
