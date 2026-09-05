package com.hireAI.TalentForge.repository;

import com.hireAI.TalentForge.entity.Application;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AppRepository extends JpaRepository<Application,Long> {
    boolean existsByCandidateIdAndJobId(Long candidateId,Long jobId);
    List<Application> findByJobIdAndJobRecruiterId(Long jobId,Long recruiterId);

}
