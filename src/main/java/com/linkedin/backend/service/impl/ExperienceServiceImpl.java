package com.linkedin.backend.service.impl;

import com.linkedin.backend.dto.ExperienceRequest;
import com.linkedin.backend.dto.ExperienceResponse;
import com.linkedin.backend.entity.Experience;
import com.linkedin.backend.entity.UserProfile;
import com.linkedin.backend.repository.ExperienceRepository;
import com.linkedin.backend.repository.UserProfileRepository;
import com.linkedin.backend.service.ExperienceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ExperienceServiceImpl implements ExperienceService {

    @Autowired
    private UserProfileRepository userProfileRepository;

    @Autowired
    private ExperienceRepository experienceRepository;

    @Override
    public ExperienceResponse addExperience(Long userId, ExperienceRequest request) {
        UserProfile user = userProfileRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Experience exp = new Experience();
        exp.setTitle(request.getTitle());
        exp.setCompany(request.getCompany());
        exp.setLocation(request.getLocation());
        exp.setStartDate(request.getStartDate());
        exp.setEndDate(request.getEndDate());
        exp.setDescription(request.getDescription());
        exp.setUserProfile(user);

        experienceRepository.save(exp);

        return mapToResponse(exp);
    }

    @Override
    public ExperienceResponse updateExperience(Long expId, ExperienceRequest request) {
        Experience exp = experienceRepository.findById(expId)
                .orElseThrow(() -> new RuntimeException("Experience not found"));

        exp.setTitle(request.getTitle());
        exp.setCompany(request.getCompany());
        exp.setLocation(request.getLocation());
        exp.setStartDate(request.getStartDate());
        exp.setEndDate(request.getEndDate());
        exp.setDescription(request.getDescription());

        experienceRepository.save(exp);

        return mapToResponse(exp);
    }

    @Override
    public void deleteExperience(Long expId) {
        Experience exp = experienceRepository.findById(expId)
                .orElseThrow(() -> new RuntimeException("Experience not found"));

        experienceRepository.delete(exp);
    }

    @Override
    public List<ExperienceResponse> getUserExperiences(Long userId) {
        List<Experience> list = experienceRepository.findByUserProfile_Id(userId);

        List<ExperienceResponse> resList = new ArrayList<>();
        for (Experience e : list) {
            resList.add(mapToResponse(e));
        }
        return resList;
    }

    private ExperienceResponse mapToResponse(Experience e) {
        ExperienceResponse res = new ExperienceResponse();
        res.setId(e.getId());
        res.setTitle(e.getTitle());
        res.setCompany(e.getCompany());
        res.setLocation(e.getLocation());
        res.setStartDate(e.getStartDate());
        res.setEndDate(e.getEndDate());
        res.setDescription(e.getDescription());
        return res;
    }
}
