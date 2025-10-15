package com.project2025.ResumeBuilder.repository;

import java.util.List;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.project2025.ResumeBuilder.model.AdminLogin;
import com.project2025.ResumeBuilder.model.Register;

@Repository
@Qualifier("admlogrepo")
public interface AdminLoginRepository extends JpaRepository<AdminLogin,Integer>{
	List<AdminLogin> findAllByEmailidAndPassword(String emailid, String password);

}
