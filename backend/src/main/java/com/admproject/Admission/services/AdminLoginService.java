package com.admproject.Admission.services;

import java.util.List;

import com.admproject.Admission.model.AdminLogin;

public interface AdminLoginService {
	List<AdminLogin> login(String email, String password);
}
