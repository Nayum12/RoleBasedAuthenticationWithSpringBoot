package com.springboot.springsecurity.service;

import org.springframework.security.core.userdetails.User;
import org.springframework.stereotype.Service;

import com.springboot.springsecurity.entity.Users;
import com.springboot.springsecurity.repository.UserRepo;
@Service
public class UserService {
	UserRepo userRepo;

	public UserService(UserRepo userRepo) {
		super();
		this.userRepo = userRepo;
	}
	public String userResponce(String name) {
		return "Hello "+ name + "Welcome. your Role is User";
	}
	public String adminResponce(String name) {
		return "Hello "+name+" Welcome . Your Role is Admin";
	}
	public String getUserRole(String username, String password) {
		Users ref = userRepo.findByUsername(username);
		if(ref != null) {
			if(ref.getPassword().equals(password)) {
				return ref.getRole();
			}
			else {
				return "invalid";
			}
		}
		return "incorrect";
		
	}

}
