package com.hireAI.TalentForge.service.impl;

import com.hireAI.TalentForge.dto.application.ApplicationDetailResponse;
import com.hireAI.TalentForge.dto.application.ApplicationResponse;
import com.hireAI.TalentForge.entity.Application;
import com.hireAI.TalentForge.entity.User;
import com.hireAI.TalentForge.enums.Role;
import com.hireAI.TalentForge.repository.AppRepository;
import com.hireAI.TalentForge.security.CustomUserDetails;
import com.hireAI.TalentForge.security.SecurityUtils;
import com.hireAI.TalentForge.service.Interface.ApplicationService;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class AppServiceImpl implements ApplicationService {

    private final AppRepository appRepository;
    private final SecurityUtils securityUtils;
    public AppServiceImpl(AppRepository appRepository,SecurityUtils securityUtils){
        this.appRepository=appRepository;
        this.securityUtils=securityUtils;
    }


    @Override
    public ApplicationResponse apply(Application application) {
        User candidate=securityUtils.getCurrentUser();
        if (candidate.getRole()== Role.ROLE_RECRUITER){
            throw new RuntimeException("Whats the matter dock , are you a candidate   ");
        }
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

    @Override
    public List<ApplicationDetailResponse> getApplicationsForJob(Long jobId) {
        User recruiter=securityUtils.getCurrentUser();
        List<Application> detail=appRepository.findByJobIdAndJobRecruiterId(jobId,recruiter.getId());
        List<ApplicationDetailResponse> response=new ArrayList<>();
        for(Application detailedInfo: detail){
            ApplicationDetailResponse eachResponse=new ApplicationDetailResponse();
            eachResponse.setApplicationId(detailedInfo.getId());
            String firstName=detailedInfo.getCandidate().getFirstName();
            String middleName=detailedInfo.getCandidate().getMiddleName();
            String lastName=detailedInfo.getCandidate().getLastName();
            boolean isMiddleNamePresent =
                    middleName != null && !middleName.isEmpty();
            String fullName = isMiddleNamePresent?
                    firstName + " " + middleName + " " + lastName
                    : firstName + " " + lastName;
            eachResponse.setCandidateName(fullName);
            eachResponse.setCandidateEmail(detailedInfo.getCandidate().getEmail());
            eachResponse.setJobId(detailedInfo.getJob().getId());
            eachResponse.setAppliedAt(detailedInfo.getAppliedAt());
            response.add(eachResponse);
        }
        return response;
    }
}
