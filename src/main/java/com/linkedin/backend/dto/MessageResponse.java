package com.linkedin.backend.dto;

import lombok.Data;

@Data
public class MessageResponse {
    private Long messageId;
    private String senderName;
    private String content;
}
