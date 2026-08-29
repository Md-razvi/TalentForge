package com.hireAI.TalentForge.service.Interface;

import com.hireAI.TalentForge.dto.application.ApplicationResponse;
import com.hireAI.TalentForge.entity.Application;

public interface ApplicationService {
    ApplicationResponse apply(Application application);
}
