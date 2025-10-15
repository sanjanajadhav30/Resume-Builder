package com.project2025.ResumeBuilder.repository;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.project2025.ResumeBuilder.model.EducationQualification;

@Repository
@Qualifier("educqualrepo")
public interface EducationQuaRepository extends JpaRepository<EducationQualification,Integer>{

}
