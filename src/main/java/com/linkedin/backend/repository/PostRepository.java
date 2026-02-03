package com.linkedin.backend.repository;

import com.linkedin.backend.entity.Post;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface PostRepository extends JpaRepository<Post, Long> {

    List<Post> findByUserProfile_IdOrderByCreatedAtDesc(Long userId);
}
