package com.example.bookstore.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.bookstore.model.User;


public interface UserRepository extends JpaRepository<User, String>{
	
	List<User> findByUsername(String username);
	
	List<User> findByPassword(String pwd);
	
	
	Optional<User> findByUsernameAndPassword(String usernmae, String pwd);

}
