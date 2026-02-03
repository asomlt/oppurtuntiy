package com.linkedin.backend.service;

import com.linkedin.backend.dto.*;

import java.util.List;

public interface FeedService {

    PostResponse createPostFromAccount(Long userAccountId, PostRequest request);

    List<PostResponse> getFeedFromAccount(Long userAccountId);

    CommentResponse addCommentFromAccount(
            Long userAccountId,
            Long postId,
            CommentRequest request
    );

    void likePostFromAccount(Long userAccountId, Long postId);
}
