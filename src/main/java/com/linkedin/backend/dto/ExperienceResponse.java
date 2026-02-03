package com.linkedin.backend.dto;

import lombok.Data;

@Data
public class ExperienceResponse {
    private Long id;
    private String title;
    private String company;
    private String location;
    private String startDate;
    private String endDate;
    private String description;
}
