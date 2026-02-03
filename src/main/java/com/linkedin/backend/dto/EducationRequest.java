package com.linkedin.backend.dto;

import lombok.Data;

@Data
public class EducationRequest {
    private String school;
    private String degree;
    private String fieldOfStudy;
    private String startDate;
    private String endDate;
    private String description;
}
