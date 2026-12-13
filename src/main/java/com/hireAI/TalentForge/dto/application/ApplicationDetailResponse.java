package com.hireAI.TalentForge.dto.application;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class ApplicationDetailResponse {
    private Long applicationId;
    private Long jobId;
    private String candidateName;
    private String candidateEmail;
    private LocalDateTime appliedAt;
}
