package com.hireAI.TalentForge.service.impl;

import com.hireAI.TalentForge.dto.application.ApplicationResponse;
import com.hireAI.TalentForge.entity.Application;
import com.hireAI.TalentForge.repository.AppRepository;
import com.hireAI.TalentForge.service.Interface.ApplicationService;
import org.springframework.stereotype.Service;

@Service
public class AppServiceImpl implements ApplicationService {

    private final AppRepository appRepository;
    public AppServiceImpl(AppRepository appRepository){
        this.appRepository=appRepository;
    }


    @Override
    public ApplicationResponse apply(Application application) {
        return null;
    }
}
