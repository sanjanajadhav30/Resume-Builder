package com.project2025.ResumeBuilder.repository;

import java.util.List;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.project2025.ResumeBuilder.model.PersonalInformation;
import com.project2025.ResumeBuilder.model.Register;

@Repository
@Qualifier("perinforepo")
public interface PersonalInfoRepository extends JpaRepository<PersonalInformation,Integer>{
	List<PersonalInformation> findByEmailid(String emailid);

}
