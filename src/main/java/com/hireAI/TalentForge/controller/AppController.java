package com.hireAI.TalentForge.controller;

import com.hireAI.TalentForge.dto.application.ApplicationResponse;
import com.hireAI.TalentForge.entity.Application;
import com.hireAI.TalentForge.service.Interface.ApplicationService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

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
}
