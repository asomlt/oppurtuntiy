package com.linkedin.backend.controller;

import com.linkedin.backend.dto.EducationRequest;
import com.linkedin.backend.dto.EducationResponse;
import com.linkedin.backend.service.EducationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/education")
public class EducationController {

    @Autowired
    private EducationService educationService;

    @PostMapping("/{userId}")
    public EducationResponse add(
            @PathVariable Long userId,
            @RequestBody EducationRequest req) {
        return educationService.addEducation(userId, req);
    }

    @PutMapping("/{eduId}")
    public EducationResponse update(
            @PathVariable Long eduId,
            @RequestBody EducationRequest req) {
        return educationService.updateEducation(eduId, req);
    }

    @DeleteMapping("/{eduId}")
    public String delete(@PathVariable Long eduId) {
        educationService.deleteEducation(eduId);
        return "Education deleted";
    }

    @GetMapping("/{userId}")
    public List<EducationResponse> get(@PathVariable Long userId) {
        return educationService.getEducationByUser(userId);
    }
}
