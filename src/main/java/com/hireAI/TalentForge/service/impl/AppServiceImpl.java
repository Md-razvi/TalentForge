package com.hireAI.TalentForge.service.impl;

import com.hireAI.TalentForge.dto.application.ApplicationResponse;
import com.hireAI.TalentForge.entity.Application;
import com.hireAI.TalentForge.entity.User;
import com.hireAI.TalentForge.repository.AppRepository;
import com.hireAI.TalentForge.security.CustomUserDetails;
import com.hireAI.TalentForge.service.Interface.ApplicationService;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class AppServiceImpl implements ApplicationService {

    private final AppRepository appRepository;
    public AppServiceImpl(AppRepository appRepository){
        this.appRepository=appRepository;
    }


    @Override
    public ApplicationResponse apply(Application application) {
        CustomUserDetails userDetails =
                (CustomUserDetails) SecurityContextHolder
                        .getContext()
                        .getAuthentication()
                        .getPrincipal();
        User candidate=userDetails.getUser();
        application.setCandidate(candidate);

        boolean appliedAlready=appRepository.existsByCandidateIdAndJobId(candidate.getId(),application.getJob().getId());
        if (appliedAlready) {
            throw new RuntimeException("You have already applied for this job");
        }
        application.setAppliedAt(LocalDateTime.now());
        Application savedApplication=appRepository.save(application);

        ApplicationResponse finalResult=new ApplicationResponse();
        finalResult.setApp_Id(savedApplication.getId());
        finalResult.setJobId(savedApplication.getJob().getId());

        finalResult.setMessage("Application submitted successfully");
        return finalResult;
    }
}
