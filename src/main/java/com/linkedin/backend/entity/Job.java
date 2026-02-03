package com.linkedin.backend.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;
import java.util.List;

@Data
@Entity
@Table(name = "job")
public class Job {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private String company;
    private String location;
    private String employmentType; // FULL_TIME, PART_TIME, INTERNSHIP
    private String description;
    private LocalDateTime postedAt;

    @ManyToOne
    @JoinColumn(name = "posted_by_id")
    private UserProfile postedBy;

    @OneToMany(mappedBy = "job", cascade = CascadeType.ALL)
    private List<JobApplication> applications;
}
