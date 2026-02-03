package com.linkedin.backend.dto;

import lombok.Data;

@Data
public class ExperienceRequest {
    private String title;
    private String company;
    private String location;
    private String startDate; // String for easy JSON handling
    private String endDate;   // null means currently working
    private String description;
}
