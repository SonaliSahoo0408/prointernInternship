package com.prointern.serviceimpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.prointern.model.User;
import com.prointern.repository.UserRepository;
import com.prointern.service.AdminService;

@Service
public class AdminServiceImpl implements AdminService{
	
	@Autowired
	public UserRepository userRepository;
	
	@Override
	public List<User> listAllUsers() {
		return userRepository.findAll();
	}
}
