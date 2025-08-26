package com.admproject.Admission.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.admproject.Admission.model.AdminLogin;
import com.admproject.Admission.services.AdminLoginService;

@RestController
@RequestMapping("/admissionsystem/")
@CrossOrigin(origins = "http://localhost:4200")
public class AdminLoginController {
	
	@Autowired
	private AdminLoginService as;
	
	@GetMapping("/adminlogin/{email}/{password}")
	public List<AdminLogin> login(@PathVariable("email") String e, @PathVariable("password") String p) {
		return as.login(e, p);
	}
}
