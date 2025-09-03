package com.prointern.service;

import java.util.List;

import com.prointern.model.User;

public interface UserService {
	public String saveUser(User user);
	public User getUserByEmail(String email);
	public String updatePasswordByEmail(String email, String password);
	public String loginUser(String email,String password);
}
