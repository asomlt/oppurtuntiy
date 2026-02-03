package com.linkedin.backend.dto;

import lombok.Data;

@Data
public class CommentResponse {
    private Long commentId;
    private String content;
    private String commenterName;
}
