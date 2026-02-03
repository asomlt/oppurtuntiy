package com.linkedin.backend.service.impl;

import com.linkedin.backend.dto.*;
import com.linkedin.backend.entity.Post;
import com.linkedin.backend.entity.PostReaction;
import com.linkedin.backend.entity.UserAccount;
import com.linkedin.backend.repository.PostReactionRepository;
import com.linkedin.backend.repository.PostRepository;
import com.linkedin.backend.repository.UserAccountRepository;
import com.linkedin.backend.service.FeedService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class FeedServiceImpl implements FeedService {

    @Autowired
    private PostRepository postRepository;

    @Autowired
    private PostReactionRepository postReactionRepository;

    @Autowired
    private UserAccountRepository userAccountRepository;

    @Override
    public List<PostResponse> getFeedFromAccount(Long userAccountId) {

        List<Post> posts = postRepository.findAll();

        return posts.stream().map(post -> {

            PostResponse response = new PostResponse();
            response.setPostId(post.getId());
            response.setContent(post.getContent());

            // ✅ SAFE AUTHOR NAME
            response.setAuthorName(
                    post.getUserAccount() != null
                            ? post.getUserAccount().getEmail()
                            : "Unknown"
            );

            // ✅ LIKE COUNT
            List<PostReaction> reactions =
                    postReactionRepository.findByPostId(post.getId());

            response.setLikeCount(reactions.size());

            // ✅ LIKED BY ME
            boolean likedByMe = reactions.stream()
                    .anyMatch(r ->
                            r.getUserAccount() != null &&
                            r.getUserAccount().getId().equals(userAccountId)
                    );

            response.setLikedByMe(likedByMe);

            return response;
        }).collect(Collectors.toList()); // ✅ JAVA 8/11 SAFE
    }

    @Override
    public void likePostFromAccount(Long userAccountId, Long postId) {

        PostReaction existing =
                postReactionRepository
                        .findByPostIdAndUserAccountId(postId, userAccountId);

        // ✅ UNLIKE
        if (existing != null) {
            postReactionRepository.delete(existing);
            return;
        }

        Post post = postRepository.findById(postId)
                .orElseThrow(() -> new RuntimeException("Post not found"));

        UserAccount user = userAccountRepository.findById(userAccountId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        PostReaction reaction = new PostReaction();
        reaction.setPost(post);
        reaction.setUserAccount(user);

        postReactionRepository.save(reaction);
    }

    @Override
    public PostResponse createPostFromAccount(Long userAccountId, PostRequest request) {
        throw new UnsupportedOperationException("Not implemented yet");
    }

    @Override
    public CommentResponse addCommentFromAccount(Long userAccountId, Long postId, CommentRequest request) {
        throw new UnsupportedOperationException("Not implemented yet");
    }
}
