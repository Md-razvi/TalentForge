package com.hireAI.TalentForge.exception;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
@Setter
@Getter
public class AppErrorResponse {
    private int status;
    private String message;
    private LocalDateTime timestamp;
}
