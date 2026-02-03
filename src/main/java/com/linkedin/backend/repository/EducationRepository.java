package com.linkedin.backend.repository;

import com.linkedin.backend.entity.Education;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface EducationRepository extends JpaRepository<Education, Long> {
    List<Education> findByUserProfile_Id(Long userId);
}
