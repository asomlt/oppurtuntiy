package com.linkedin.backend.dto;

import lombok.Data;

@Data
public class UserProfileResponse {
    private Long id;
    private String fullName;
    private String headline;
    private String about;
}
