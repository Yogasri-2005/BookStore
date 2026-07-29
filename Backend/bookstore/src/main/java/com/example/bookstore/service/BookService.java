package com.example.bookstore.service;


import java.util.List;
import java.util.Optional;

import com.example.bookstore.model.Book;

public interface BookService {
	
	List<Book> getAllBooks();
	
	Optional<Book> searchBook(int bookId);
	
	Book addNewBook(Book newBook);
	
	void deleteBook(int bookid);
	
	List<Book> getBooksByAuthor(String author);
	
	List<Book> getBooksByPriceGreater(float price);
	
//	List<Book> gerBooksByCategory(String category);
	
	List<Book> getBooksByAuthorAndCategory(String author,String category);
	
	List<Book> searchBooksByKeyword(String title);

	
	

}
