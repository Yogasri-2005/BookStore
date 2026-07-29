package com.example.bookstore.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.bookstore.model.User;
import com.example.bookstore.repository.UserRepository;

@Service
public class UserServiceImpl implements UserService{
	
	@Autowired
	public UserRepository userRepo;

	@Override
	public List<User> getAllUsers() {
		
		return userRepo.findAll();
	}

	@Override
	public Optional<User> searchUser(String userName) {
		
		return userRepo.findById(userName);
	}

	@Override
	public User addNewUser(User newuser) {
		
		return userRepo.save(newuser);
	}

	@Override
	public void deleteUser(String userName) {
		userRepo.deleteById(userName);
		
	}

	@Override
	public Optional<User> login(String username, String pwd) {
		
		return userRepo.findByUsernameAndPassword(username, pwd);
	}

	
	

	

}
