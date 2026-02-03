package com.linkedin.backend.repository;

import com.linkedin.backend.entity.UserSkill;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

public interface UserSkillRepository extends JpaRepository<UserSkill, Long> {

	List<UserSkill> findByUserProfile_Id(Long userId);

}
