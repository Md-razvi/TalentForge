package com.hireAI.TalentForge.dto.application;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ApplicationResponse {
    private Long app_Id;
    private Long jobId;
    private String message;
}
