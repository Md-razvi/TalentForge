package com.hireAI.TalentForge.controller;

import com.hireAI.TalentForge.dto.application.ApplicationDetailResponse;
import com.hireAI.TalentForge.dto.application.ApplicationResponse;
import com.hireAI.TalentForge.entity.Application;
import com.hireAI.TalentForge.service.Interface.ApplicationService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/applications")
public class AppController {
    private final ApplicationService applicationService;
    public AppController(ApplicationService applicationService){
        this.applicationService=applicationService;
    }
    @PostMapping("/apply")
    public ApplicationResponse apply(@RequestBody Application application) {
        return applicationService.apply(application);
    }
    @GetMapping("/job/{jobId}")
    public List<ApplicationDetailResponse> getApplicationsForJob(@PathVariable Long jobId) {
        return applicationService.getApplicationsForJob(jobId);
    }
}
