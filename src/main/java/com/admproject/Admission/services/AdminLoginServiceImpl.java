package com.admproject.Admission.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import com.admproject.Admission.model.AdminLogin;
import com.admproject.Admission.repository.AdminLoginRepository;

@Service
public class AdminLoginServiceImpl implements AdminLoginService{

	@Autowired
	@Qualifier("admRepo")
	private AdminLoginRepository admRepo;
	
	@Override
	public List<AdminLogin> login(String email, String password) {
		// TODO Auto-generated method stub
		return admRepo.findByEmailIdAndPassword(email, password);
	}
	
}
