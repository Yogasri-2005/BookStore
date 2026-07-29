package com.example.bookstore.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.bookstore.dto.LoginDto;
import com.example.bookstore.model.User;
import com.example.bookstore.service.UserService;

import tools.jackson.databind.ser.jdk.UUIDSerializer;

@RestController
public class UserController {
	
	@Autowired
	private UserService uService;
	
	@GetMapping("/api/users")
	public List<User> apiForGetUsers(){
		return uService.getAllUsers();
	}
	
	@GetMapping("/api/users/{username}")
	public Optional<User> apiForSearchUser(@PathVariable String username){
		Optional<User> opt= uService.searchUser(username);
		if(opt.isEmpty())
			return Optional.ofNullable(new User());
		return opt;
	}
	
	@PostMapping("/api/users")
	public User apiForAddNewUser(@RequestBody User username) {
		Optional<User> opt=uService.searchUser(username.getUsername());
		if(opt.isEmpty())
			return uService.addNewUser(username); 
		return new User(); 
	}
	
	@PutMapping("/api/users/{username}")
	public User apiForEditUser(@PathVariable String username, @RequestBody User userName) {
		Optional<User> opt=uService.searchUser(userName.getUsername());
		if(opt.isPresent())
			return uService.addNewUser(userName);
		return new User();
		
	}
	
	@DeleteMapping("/api/users/{username}")
	public Optional<User> apiForDeleteUser(@PathVariable String username){
		Optional<User> opt=uService.searchUser(username);
		if(opt.isPresent()) {
			uService.deleteUser(username);
		}
		return opt;
	}
	
	@PostMapping("/api/users/login")  // localhost:8081/api/users/login
	public Optional<User> apiForLogin(@RequestBody LoginDto loginData){
		return uService.login(loginData.getUsername(), loginData.getPassword());
	}

}
