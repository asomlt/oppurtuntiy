package com.linkedin.backend.service.impl;

import com.linkedin.backend.dto.EducationRequest;
import com.linkedin.backend.dto.EducationResponse;
import com.linkedin.backend.entity.Education;
import com.linkedin.backend.entity.UserProfile;
import com.linkedin.backend.repository.EducationRepository;
import com.linkedin.backend.repository.UserProfileRepository;
import com.linkedin.backend.service.EducationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class EducationServiceImpl implements EducationService {

    @Autowired
    private UserProfileRepository userProfileRepository;

    @Autowired
    private EducationRepository educationRepository;

    @Override
    public EducationResponse addEducation(Long userId, EducationRequest request) {
        UserProfile user = userProfileRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Education edu = new Education();
        edu.setSchool(request.getSchool());
        edu.setDegree(request.getDegree());
        edu.setFieldOfStudy(request.getFieldOfStudy());
        edu.setStartDate(request.getStartDate());
        edu.setEndDate(request.getEndDate());
        edu.setDescription(request.getDescription());

        edu.setUserProfile(user);

        educationRepository.save(edu);

        return map(edu);
    }

    @Override
    public EducationResponse updateEducation(Long eduId, EducationRequest request) {
        Education edu = educationRepository.findById(eduId)
                .orElseThrow(() -> new RuntimeException("Education not found"));

        edu.setSchool(request.getSchool());
        edu.setDegree(request.getDegree());
        edu.setFieldOfStudy(request.getFieldOfStudy());
        edu.setStartDate(request.getStartDate());
        edu.setEndDate(request.getEndDate());
        edu.setDescription(request.getDescription());

        educationRepository.save(edu);

        return map(edu);
    }

    @Override
    public void deleteEducation(Long eduId) {
        Education edu = educationRepository.findById(eduId)
                .orElseThrow(() -> new RuntimeException("Education not found"));

        educationRepository.delete(edu);
    }

    @Override
    public List<EducationResponse> getEducationByUser(Long userId) {
        List<Education> list = educationRepository.findByUserProfile_Id(userId);

        List<EducationResponse> resList = new ArrayList<>();
        for (Education e : list) {
            resList.add(map(e));
        }
        return resList;
    }

    private EducationResponse map(Education e) {
        EducationResponse res = new EducationResponse();
        res.setId(e.getId());
        res.setSchool(e.getSchool());
        res.setDegree(e.getDegree());
        res.setFieldOfStudy(e.getFieldOfStudy());
        res.setStartDate(e.getStartDate());
        res.setEndDate(e.getEndDate());
        res.setDescription(e.getDescription());
        return res;
    }
}
