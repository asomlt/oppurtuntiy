package com.linkedin.backend.dto;

import lombok.Data;

@Data
public class NotificationResponse {
    private Long id;
    private String message;
    private boolean read;
}
