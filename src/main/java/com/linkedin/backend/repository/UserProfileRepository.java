package com.linkedin.backend.repository;

import com.linkedin.backend.entity.Post;
import com.linkedin.backend.entity.UserProfile;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

public interface UserProfileRepository extends JpaRepository<UserProfile, Long> {

	Optional<Post> findByUserAccountId(Long userAccountId);

}
