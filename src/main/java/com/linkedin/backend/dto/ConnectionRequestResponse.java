package com.linkedin.backend.dto;

import lombok.Data;

@Data
public class ConnectionRequestResponse {
    private Long requestId;
    private Long senderId;
    private String senderName;
    private String status;
}
