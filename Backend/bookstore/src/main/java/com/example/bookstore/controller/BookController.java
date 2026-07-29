package com.example.bookstore.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.bookstore.model.Book;
import com.example.bookstore.service.BookService;

@RestController
@CrossOrigin(origins = "http://127.0.0.1:5500/")

public class BookController {

	@Autowired
	private BookService boService;
	
	
	@GetMapping("/api/books")
	public List<Book> apiForGetBooks(){
		
		return boService.getAllBooks();
	}
	
	@GetMapping("/api/books/{id}")
	public Optional<Book> apiForsearchBo(@PathVariable int id){
		
		Optional<Book> opt = boService.searchBook(id);
		if(opt.isEmpty())
		return Optional.ofNullable(new Book());
		else 
			return opt;
	}
	
	@PostMapping("/api/books")
	public Book apiForAddBo(@RequestBody Book bo){
		
		Optional<Book> opt = boService.searchBook(bo.getBookId());
		if(opt.isEmpty())
			return boService.addNewBook(bo);
		return new Book();
			
	}
	
	@PutMapping("/api/books/{id}")
	public Book apiForEditbo(@PathVariable int id,@RequestBody Book bo) {
		Optional<Book> opt = boService.searchBook(id);
		if(opt.isPresent())
			return boService.addNewBook(bo);
		return new Book();
	}
	
	@DeleteMapping("/api/books/{id}")
	public Optional<Book> apiForDeletebo(@PathVariable int id){
		Optional<Book> opt = boService.searchBook(id);
		if(opt.isPresent()) {
			boService.deleteBook(id);
		}
	return opt;
}
	
	@GetMapping("/api/books/filter")   //localhost:8081/api/filter/books?author=ram
	public List<Book> apiForBooksByAuthor(@RequestParam String author){
		
		return boService.getBooksByAuthor(author);
		
	}
	
	@GetMapping("/api/books/price-filter")
	public List<Book> apiForBookByPriceGreater(@RequestParam float price){
		return boService.getBooksByPriceGreater(price);
	}
	
	@GetMapping("/api/books/book-filter") //localhost:8081/api/books/book-filter?author=ram&category=progra
	public List<Book> apiForBookByAuthorCategory(@RequestParam String author, @RequestParam String category){
		return boService.getBooksByAuthorAndCategory(author, category); 
	}
	
	@GetMapping("/api/books/search")
	public List<Book> apiForSearchBooks(@RequestParam String title){
		return boService.searchBooksByKeyword(title);
	}
	 
}
