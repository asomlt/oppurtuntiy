package com.linkedin.backend.dto;

import lombok.Data;

@Data
public class JobResponse {
    private Long jobId;
    private String title;
    private String company;
    private String location;
}
