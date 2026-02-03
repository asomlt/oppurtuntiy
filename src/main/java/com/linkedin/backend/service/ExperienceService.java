package com.linkedin.backend.service;

import com.linkedin.backend.dto.ExperienceRequest;
import com.linkedin.backend.dto.ExperienceResponse;

import java.util.List;

public interface ExperienceService {

    ExperienceResponse addExperience(Long userId, ExperienceRequest request);

    ExperienceResponse updateExperience(Long expId, ExperienceRequest request);

    void deleteExperience(Long expId);

    List<ExperienceResponse> getUserExperiences(Long userId);
}
