package com.linkedin.backend.entity;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "follower")
public class Follower {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Person who follows
    @ManyToOne
    @JoinColumn(name = "follower_id")
    private UserProfile follower;

    // Person being followed
    @ManyToOne
    @JoinColumn(name = "following_id")
    private UserProfile following;
}
