package com.weekendfirsttask.entity;

import java.time.LocalTime;

public class Purchase {
	private long purchaseId;
	private int quantity;
	private LocalTime purchaseTime;
	private Book book;
	
	//getter and setter
	public long getPurchaseId() {
		return purchaseId;
	}
	public void setPurchaseId(long purchaseId) {
		this.purchaseId = purchaseId;
	}
	public int getQuantity() {
		return quantity;
	}
	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}
	public LocalTime getPurchaseTime() {
		return purchaseTime;
	}
	public void setPurchaseTime(LocalTime purchaseTime) {
		this.purchaseTime = purchaseTime;
	}
	public Book getBook() {
		return book;
	}
	public void setBook(Book book) {
		this.book = book;
	}
		
	
	
}
