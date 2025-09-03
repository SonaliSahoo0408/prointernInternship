package com.prointern.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.prointern.model.User;
import com.prointern.service.UserService;

@RestController
@RequestMapping("/user")
public class UserController {

	@Autowired
	UserService uService;
	
	@PostMapping("/signup")
	public ResponseEntity<String> saveEmployee(@RequestBody User user) {
		return new ResponseEntity<>(uService.saveUser(user),HttpStatus.OK);
	}
	
	@PutMapping("/reset-password")
	public String updatePasswordByEmail(@RequestParam("email") String email, @RequestParam("password") String password) {
		return uService.updatePasswordByEmail(email, password);
	}
	
	@GetMapping("/getByEmail")
	public User getUserByEmail(@RequestParam String email) {
		return uService.getUserByEmail(email);
	}
	
	@GetMapping("/login")
	public String loginuser(@RequestParam("email") String email, @RequestParam("password") String password) {
		return uService.loginUser(email, password);
	}
}
