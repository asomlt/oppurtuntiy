package com.linkedin.backend.repository;

import com.linkedin.backend.entity.PostReaction;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PostReactionRepository
        extends JpaRepository<PostReaction, Long> {

    List<PostReaction> findByPostId(Long postId);

    PostReaction findByPostIdAndUserAccountId(
            Long postId,
            Long userAccountId
    );
}
