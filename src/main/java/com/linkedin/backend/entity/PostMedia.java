package com.linkedin.backend.entity;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "post_media")
public class PostMedia {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String mediaUrl; 
    private String mediaType; // IMAGE, VIDEO, DOCUMENT

    @ManyToOne
    @JoinColumn(name = "post_id")
    private Post post;
}
