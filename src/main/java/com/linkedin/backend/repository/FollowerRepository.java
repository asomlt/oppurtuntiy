package com.linkedin.backend.repository;

import com.linkedin.backend.entity.Follower;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface FollowerRepository extends JpaRepository<Follower, Long> {

    // List of users who follow this person
    List<Follower> findByFollowing_Id(Long userId);

    // List of people this person follows
    List<Follower> findByFollower_Id(Long userId);
}
