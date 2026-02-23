package com.weekendfirsttask;

import java.util.List;
import java.util.Scanner;

import com.weekendfirsttask.dao.BookDAO;
import com.weekendfirsttask.entity.Book;
import com.weekendfirsttask.util.HibernateUtil;

public class MainDriver {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        BookDAO bookDAO = new BookDAO();

        while (true) {

            try {
                System.out.println("\n===== BOOK CRUD MENU =====");
                System.out.println("1. Insert Book");
                System.out.println("2. Fetch All Books");
                System.out.println("3. Fetch Book By ID");
                System.out.println("4. Update Book Price");
                System.out.println("5. Delete Book");
                System.out.println("6. Exit");
                System.out.print("Enter choice: ");

                int choice = Integer.parseInt(sc.nextLine());

                switch (choice) {

                    case 1:
                        // INSERT
                        try {
                            Book book = new Book();

                            System.out.print("Enter Book Title: ");
                            book.setBookTitle(sc.nextLine());

                            System.out.print("Enter Book Author: ");
                            book.setBookAuthor(sc.nextLine());

                            System.out.print("Enter Book Price: ");
                            double price = Double.parseDouble(sc.nextLine());

                            if (price <= 0) {
                                throw new IllegalArgumentException("Price must be greater than 0");
                            }

                            book.setBookPrice(price);

                            Long id = bookDAO.saveBook(book);
                            System.out.println("Book inserted with ID: " + id);

                        } catch (NumberFormatException e) {
                            System.out.println("Invalid price format.");
                        } catch (Exception e) {
                            System.out.println("Error inserting book: " + e.getMessage());
                        }
                        break;

                    case 2:
                        // FETCH ALL
                        try {
                            List<Book> books = bookDAO.getAllBooks();
                            if (books.isEmpty()) {
                                System.out.println("No books found.");
                            } else {
                                for (Book b : books) {
                                    System.out.println("ID: " + b.getBookId()
                                            + " | Title: " + b.getBookTitle()
                                            + " | Author: " + b.getBookAuthor()
                                            + " | Price: " + b.getBookPrice());
                                }
                            }
                        } catch (Exception e) {
                            System.out.println("Error fetching books: " + e.getMessage());
                        }
                        break;

                    case 3:
                        // FETCH BY ID
                        try {
                            System.out.print("Enter Book ID to fetch: ");
                            long id = Long.parseLong(sc.nextLine());

                            Book fetched = bookDAO.getBookById(id);

                            if (fetched != null) {
                                System.out.println("Book Found:");
                                System.out.println("Title: " + fetched.getBookTitle());
                                System.out.println("Author: " + fetched.getBookAuthor());
                                System.out.println("Price: " + fetched.getBookPrice());
                            } else {
                                System.out.println("Book not found.");
                            }

                        } catch (NumberFormatException e) {
                            System.out.println("Invalid ID format.");
                        } catch (Exception e) {
                            System.out.println("Error fetching book: " + e.getMessage());
                        }
                        break;

                    case 4:
                        // UPDATE
                        try {
                            System.out.print("Enter Book ID to update: ");
                            long id = Long.parseLong(sc.nextLine());

                            System.out.print("Enter New Price: ");
                            double newPrice = Double.parseDouble(sc.nextLine());

                            if (newPrice <= 0) {
                                throw new IllegalArgumentException("Price must be greater than 0");
                            }

                            bookDAO.updateBookPrice(id, newPrice);
                            System.out.println("Book price updated successfully.");

                        } catch (NumberFormatException e) {
                            System.out.println("Invalid input format.");
                        } catch (IllegalArgumentException e) {
                            System.out.println(e.getMessage());
                        } catch (Exception e) {
                            System.out.println("Error updating book: " + e.getMessage());
                        }
                        break;

                    case 5:
                        // DELETE
                        try {
                            System.out.print("Enter Book ID to delete: ");
                            long id = Long.parseLong(sc.nextLine());

                            bookDAO.deleteBook(id);
                            System.out.println("Book deleted successfully.");

                        } catch (NumberFormatException e) {
                            System.out.println("Invalid ID format.");
                        } catch (IllegalArgumentException e) {
                            System.out.println(e.getMessage());
                        } catch (Exception e) {
                            System.out.println("Error deleting book: " + e.getMessage());
                        }
                        break;

                    case 6:
                        System.out.println("Exiting...");
                        HibernateUtil.shutdown();
                        sc.close();
                        return;

                    default:
                        System.out.println("Invalid choice.");
                }

            } catch (Exception e) {
                System.out.println("Unexpected error: " + e.getMessage());
            }
        }
    }
}