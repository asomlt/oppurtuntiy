package com.linkedin.backend.entity;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "connection_request")
public class ConnectionRequest {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // User who sends the request
    @ManyToOne
    @JoinColumn(name = "sender_id")
    private UserProfile sender;

    // User who receives the request
    @ManyToOne
    @JoinColumn(name = "receiver_id")
    private UserProfile receiver;

    private String status; 
    // values: PENDING, ACCEPTED, REJECTED
}
