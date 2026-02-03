package com.linkedin.backend.entity;
import jakarta.persistence.*;
import lombok.Data;

import java.util.List;

@Data
@Entity
@Table(name = "user_profile")
public class UserProfile {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String fullName;
    private String headline;
    private String about;

    @OneToOne
    @JoinColumn(name = "user_account_id")
    private UserAccount userAccount;

    @OneToOne(mappedBy = "userProfile", cascade = CascadeType.ALL)
    private ContactInformation contactInformation;

    @OneToMany(mappedBy = "userProfile", cascade = CascadeType.ALL)
    private List<Experience> experiences;

    @OneToMany(mappedBy = "userProfile", cascade = CascadeType.ALL)
    private List<Education> educationList;

    @OneToMany(mappedBy = "userProfile", cascade = CascadeType.ALL)
    private List<UserSkill> userSkills;
}
