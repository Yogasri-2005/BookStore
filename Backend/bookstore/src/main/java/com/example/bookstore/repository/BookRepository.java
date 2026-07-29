package com.example.bookstore.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;


import com.example.bookstore.model.Book;

public interface BookRepository extends JpaRepository<Book, Integer>{
	
	List<Book> findByAuthor(String author);  // select *from Book where author = ?
	
	List<Book> findByCategory(String category);
	
   // select *from book where category=?
	
	List<Book> findByAuthorAndCategory(String author, String category);
	// select*from book where author=? and category=?
	
	List<Book> findByPriceGreaterThan(float price);
	
//	List<Book> findByPriceLessThan(float price); 
	
	List<Book> findByTitleContainingIgnoreCase(String title);
	

}
