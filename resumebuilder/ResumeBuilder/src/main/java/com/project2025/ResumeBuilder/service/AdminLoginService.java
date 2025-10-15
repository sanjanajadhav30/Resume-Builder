package com.project2025.ResumeBuilder.service;

import java.util.List;

import com.project2025.ResumeBuilder.model.AdminLogin;
import com.project2025.ResumeBuilder.model.Register;

public interface AdminLoginService {
	AdminLogin insert(AdminLogin al);
	void delete(int id);
	AdminLogin update(int id,AdminLogin al);
	AdminLogin search(int id);
	List<AdminLogin> getAll();
	List<AdminLogin> login(String emailid,String password);


}
