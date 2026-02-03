package com.linkedin.backend.controller;

import com.linkedin.backend.dto.ExperienceRequest;
import com.linkedin.backend.dto.ExperienceResponse;
import com.linkedin.backend.service.ExperienceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/experience")
public class ExperienceController {

    @Autowired
    private ExperienceService experienceService;

    @PostMapping("/{userId}")
    public ExperienceResponse addExperience(
            @PathVariable Long userId,
            @RequestBody ExperienceRequest request) {

        return experienceService.addExperience(userId, request);
    }

    @PutMapping("/{expId}")
    public ExperienceResponse updateExperience(
            @PathVariable Long expId,
            @RequestBody ExperienceRequest request) {

        return experienceService.updateExperience(expId, request);
    }

    @DeleteMapping("/{expId}")
    public String deleteExperience(@PathVariable Long expId) {
        experienceService.deleteExperience(expId);
        return "Experience deleted successfully";
    }

    @GetMapping("/{userId}")
    public List<ExperienceResponse> getUserExperiences(@PathVariable Long userId) {
        return experienceService.getUserExperiences(userId);
    }
}
