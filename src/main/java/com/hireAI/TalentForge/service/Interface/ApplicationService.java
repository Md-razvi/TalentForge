package com.hireAI.TalentForge.service.Interface;
import com.hireAI.TalentForge.dto.application.ApplicationDetailResponse;
import com.hireAI.TalentForge.dto.application.ApplicationResponse;
import com.hireAI.TalentForge.entity.Application;
import java.util.List;

public interface ApplicationService {
    ApplicationResponse apply(Application application);
    List<ApplicationDetailResponse> getApplicationsForJob(Long jobId);
}
