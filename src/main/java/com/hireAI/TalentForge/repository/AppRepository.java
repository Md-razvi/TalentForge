package com.hireAI.TalentForge.repository;

import com.hireAI.TalentForge.entity.Application;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AppRepository extends JpaRepository<Application,Long> {

}
