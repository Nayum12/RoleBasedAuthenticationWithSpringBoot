package com.springboot.springsecurity.Controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.springboot.springsecurity.entity.UserDTO;
import com.springboot.springsecurity.service.UserService;
@RestController
@RequestMapping("/user/api")
public class UserController {
	UserService service;

	public UserController(UserService service) {
		super();
		this.service = service;
	}
	@GetMapping("/login")
	public Map<String,String >login(UserDTO userdto) {
		String username = userdto.getUsername();
		String password = userdto.getPassword();
		String role = service.getUserRole(username, password);
		String message = null;
		if(!(role.equals("invalid") || role.equals("incorrect"))) {
			if(role.equals("user")) {
				message = service.userResponce(username);
			}
			else {
				message = service.adminResponce(username);
			}
		}
		else {
			if(role.equals("invalid")) {
				message = "Invalid username or password ";
			}
			else {
				message = "user with " + username + " doesnot exit";
			}
		}
		Map<String,String> responce = new HashMap<>();
		responce.put("message", message);
		return responce;
	}
}
