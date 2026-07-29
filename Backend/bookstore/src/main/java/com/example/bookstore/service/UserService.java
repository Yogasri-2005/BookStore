package com.example.bookstore.service;

import java.util.List;
import java.util.Optional;

import com.example.bookstore.model.User;

public interface UserService {
	
	List<User> getAllUsers();
	
	Optional<User> searchUser(String userName);
	
	User addNewUser(User newuser); 
	
	void deleteUser(String userName);
	
	Optional<User> login(String username, String pwd);
	
	
}
