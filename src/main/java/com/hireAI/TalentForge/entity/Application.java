package com.hireAI.TalentForge.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
public class Application {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name="candidate_id")
    private User candidate;

    @ManyToOne
    @JoinColumn(name="job_id")
    private Job job;

    private LocalDateTime appliedAt;
}
