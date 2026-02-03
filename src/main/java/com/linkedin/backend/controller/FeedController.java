package com.linkedin.backend.controller;

import com.linkedin.backend.dto.CommentRequest;
import com.linkedin.backend.dto.CommentResponse;
import com.linkedin.backend.dto.PostRequest;
import com.linkedin.backend.dto.PostResponse;
import com.linkedin.backend.service.FeedService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/feed")
public class FeedController {

    @Autowired
    private FeedService feedService;

    // ================================
    // CREATE POST
    // ================================
    @PostMapping("/post")
    public PostResponse createPost(
            HttpServletRequest request,
            @RequestBody PostRequest postRequest) {

        Long userAccountId =
                (Long) request.getAttribute("userAccountId");

        System.out.println("🔥 CREATE POST HIT");
        System.out.println("USER ID = " + userAccountId);
        System.out.println("CONTENT = " + postRequest.getContent());

        return feedService.createPostFromAccount(
                userAccountId, postRequest
        );
    }

    // ================================
    // GET FEED (own feed)
    // ================================
    @GetMapping
    public List<PostResponse> getFeed(HttpServletRequest request) {

        Long userAccountId =
                (Long) request.getAttribute("userAccountId");

        return feedService.getFeedFromAccount(userAccountId);
    }
   


    // ================================
    // COMMENT ON POST
    // ================================
    @PostMapping("/{postId}/comment")
    public CommentResponse commentOnPost(
            @PathVariable Long postId,
            HttpServletRequest request,
            @RequestBody CommentRequest commentRequest) {

        Long userAccountId =
                (Long) request.getAttribute("userAccountId");

        return feedService.addCommentFromAccount(
                userAccountId, postId, commentRequest
        );
    }

    // ================================
    // LIKE POST
    // ================================
    @PostMapping("/{postId}/like")
    public String likePost(
            @PathVariable Long postId,
            HttpServletRequest request) {

        Long userAccountId =
                (Long) request.getAttribute("userAccountId");

        feedService.likePostFromAccount(
                userAccountId, postId
        );

        return "Post liked";
    }
   
}
