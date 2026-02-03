package com.linkedin.backend.dto;

import lombok.Data;

@Data
public class JobApplicationResponse {
    private Long applicationId;
    private Long applicantId;
    private String applicantName;
}
