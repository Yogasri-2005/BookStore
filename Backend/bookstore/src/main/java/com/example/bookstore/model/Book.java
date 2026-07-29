package com.example.bookstore.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Book {
	
	@Id
	private Integer bookId;
	private String title;
	private String author;
	private String category;
	private String imgurl;
	private Float price;
	private Integer stockCount;
	
	public Book() {
		}

	
	public Book(Integer bookId, String title, String author, String category, String imgurl, Float price,
			Integer stockCount) {
		
		this.bookId = bookId;
		this.title = title;
		this.author = author;
		this.category = category;
		this.imgurl = imgurl;
		this.price = price;
		this.stockCount = stockCount;
	}


	public Integer getBookId() {
		return bookId;
	}

	public void setBookId(Integer bookId) {
		this.bookId = bookId;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getAuthor() {
		return author;
	}

	public void setAuthor(String author) {
		this.author = author;
	}

	public String getCategory() {
		return category;
	}

	public void setCategory(String category) {
		this.category = category;
	}
	
	

	public String getImgurl() {
		return imgurl;
	}


	public void setImgurl(String imgurl) {
		this.imgurl = imgurl;
	}


	public Float getPrice() {
		return price;
	}

	public void setPrice(Float price) {
		this.price = price;
	}

	public Integer getStockCount() {
		return stockCount;
	}

	public void setStockCount(Integer stockCount) {
		this.stockCount = stockCount;
	}
	
	

	
}
