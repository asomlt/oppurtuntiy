package com.linkedin.backend.dto;

import lombok.Data;

@Data
public class PostResponse {

    private Long postId;
    private String content;
    private String authorName;

    // 🔥 LIKE FEATURE
    private int likeCount;
    private boolean likedByMe;
}
