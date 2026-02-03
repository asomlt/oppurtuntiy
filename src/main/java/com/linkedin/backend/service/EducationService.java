package com.linkedin.backend.service;

import com.linkedin.backend.dto.EducationRequest;
import com.linkedin.backend.dto.EducationResponse;

import java.util.List;

public interface EducationService {

    EducationResponse addEducation(Long userId, EducationRequest request);

    EducationResponse updateEducation(Long eduId, EducationRequest request);

    void deleteEducation(Long eduId);

    List<EducationResponse> getEducationByUser(Long userId);
}
