package com.weekendfirsttask.service;


import java.util.List;

import com.weekendfirsttask.dao.BookDAO;
import com.weekendfirsttask.entity.Book;

public class BookService {

    private BookDAO bookdao = new BookDAO();

    //for insertion 
    public Long addBook(Book book) {
        if (book.getBookPrice() <= 0) {
            throw new IllegalArgumentException("price should be more than 0.");
        }
        return bookdao.saveBook(book);
    }

    // for fetch by Id
    public Book fetchBookById(long id) {
        Book book = bookdao.getBookById(id);
        if (book == null) {
            throw new IllegalArgumentException("this Book is not there.");
        }
        return book;
    }

    // fetch all
    public  List<Book> fetchAllBooks() {
        return  bookdao.getAllBooks();
    }

    // UPDATE
    public void updateBookPrice(long id, double newPrice) {
        if (newPrice<= 0) {
            throw new IllegalArgumentException("sorry cannot be 0");
        }
        bookdao.updateBookPrice(id, newPrice);
    }

    // DELETE
    public void removeBook(long id) {
        bookdao.deleteBook(id);
    }
}