package com.prointern.serviceimpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.prointern.exception.UserNotFoundException;
import com.prointern.model.User;
import com.prointern.repository.UserRepository;
import com.prointern.service.UserService;

@Service
public class UserServiceImpl implements UserService {
	
	@Autowired
	public UserRepository userRepository;

	@Override
	public String saveUser(User newUser) {
		List<User> allUsers = userRepository.findAll();
		System.out.println(allUsers+"\n\n");
		for (User user : allUsers) {
			if(newUser.getEmail().equals(user.getEmail())) {
				System.out.println(user.getEmail()+"\n\n");
				throw new UserNotFoundException("Email id is already registered");}
		}
		userRepository.save(newUser);
		return "Email registered Successfully.";
	}

	@Override
	public User getUserByEmail(String email) {
		User user = userRepository.getUserByEmail(email);
		if(user==null) throw new UserNotFoundException("Email Id is not registered.");
		else return user;
	}

	@Override
	public String updatePasswordByEmail(String email, String password) {
		User user= userRepository.getUserByEmail(email);
		//verification code
		if(!user.equals(null)) {
		user.setPassword(password);
		userRepository.save(user);
		return "Password updated successfully";
		}else {
			throw new UserNotFoundException("Email address is not registered.");
		}
	}

	@Override
	public String loginUser(String email, String password) {
		User user = userRepository.getUserByEmail(email);
		if(user==null) throw new UserNotFoundException("Invalid Email address");
		else if(user.getPassword().equals(password)) return "Login Successfully";
		else throw new UserNotFoundException("Invalid Password");
	}

}
