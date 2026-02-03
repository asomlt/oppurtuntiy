package com.linkedin.backend.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "notification")
public class Notification {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String type; 
    // LIKE_POST, COMMENT_POST, JOB_APPLIED, MESSAGE_RECEIVED, PROFILE_VIEWED

    private String message;

    private boolean readStatus;  // read or unread
    private LocalDateTime createdAt;

    // The user who receives the notification
    @ManyToOne
    @JoinColumn(name = "receiver_id")
    private UserProfile receiver;

    // The user who triggered the notification (actor)
    @ManyToOne
    @JoinColumn(name = "actor_id")
    private UserProfile actor;

    // Optional: reference ID of the post/message/job
    private Long referenceId;
}
