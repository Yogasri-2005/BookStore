package com.example.bookstore.service;

import java.util.List;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.bookstore.model.Book;
import com.example.bookstore.repository.BookRepository;

@Service
public class BookServiceImpl implements BookService
{
	@Autowired
	public BookRepository boRepo;
	
	@Override
	public List<Book> getAllBooks() {
		
		return boRepo.findAll();
	}

	@Override
	public Optional<Book> searchBook(int bookId) {
		
		return boRepo.findById(bookId);
	}

	@Override
	public Book addNewBook(Book newBook) {
		
		return boRepo.save(newBook);
	}

	@Override
	public void deleteBook(int bookid) {
		
		boRepo.deleteById(bookid);
		
	}

	@Override
	public List<Book> getBooksByAuthor(String author) {
		
		return boRepo.findByAuthor(author); 
	}

	@Override
	public List<Book> getBooksByPriceGreater(float price) {
		
		return boRepo.findByPriceGreaterThan(price);
	}

	@Override
	public List<Book> getBooksByAuthorAndCategory(String author, String category) {
		
		return boRepo.findByAuthorAndCategory(author, category);
	}

	@Override
	public List<Book> searchBooksByKeyword(String title) {
		// TODO Auto-generated method stub
		return boRepo.findByTitleContainingIgnoreCase(title);
	}

	

//	@Override
//	public List<Book> gerBooksByCategory(String category) {
		
//		return null;
	//}

	
	
	

}
