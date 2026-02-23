package com.weekendfirsttask.test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import com.weekendfirsttask.entity.Book;
import com.weekendfirsttask.service.BookService;

public class BookServiceTest {

    private BookService bookService;
    private Long testBookId;

    @BeforeEach
    void setUp() {
        bookService = new BookService();

        // runs everytime before any event happen
        Book book = new Book();
        book.setBookTitle("Candor Techspace");
        book.setBookAuthor("Shakespeer");
        book.setBookPrice(5999);

        testBookId = bookService.addBook(book);
    }

    @AfterEach
    void cleanUp() {
        if (testBookId != null) {
            try {
                bookService.removeBook(testBookId);
            } catch (Exception ignored) {}
        }
    }

    @Test
    void testAddBook() {
        Book book = new Book();
        book.setBookTitle("Happy day");
        book.setBookAuthor("Ramesh");
        book.setBookPrice(1500);

        Long id = bookService.addBook(book);

        assertNotNull(id);
        bookService.removeBook(id); 
    }

    @Test
    void testFetchBookById() {
        Book fetched = bookService.fetchBookById(testBookId);

        assertEquals("JUnit Test Book", fetched.getBookTitle());
    }

    @Test
    void testUpdateBookPrice() {
        bookService.updateBookPrice(testBookId, 999);
        Book updated = bookService.fetchBookById(testBookId);
        assertEquals(999, updated.getBookPrice());
    }

    @Test
    void testDeleteBook() {
        bookService.removeBook(testBookId);

        Exception exception = assertThrows(
                IllegalArgumentException.class,
                () -> bookService.fetchBookById(testBookId)
        );

        assertEquals("Book not found", exception.getMessage());

        testBookId = null; 
    }

    @Test
    void testInvalidPrice() {

        Book book = new Book();
        book.setBookTitle("Invalid");
        book.setBookAuthor("Invalid");
        book.setBookPrice(-10);

        Exception exception = assertThrows(
                IllegalArgumentException.class,
                () -> bookService.addBook(book)
        );

        assertEquals("Price must be greater than 0", exception.getMessage());
    }
}
