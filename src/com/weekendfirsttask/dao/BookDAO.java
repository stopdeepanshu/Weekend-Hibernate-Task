package com.weekendfirsttask.dao;


import java.util.List;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.weekendfirsttask.entity.Book;
import com.weekendfirsttask.util.HibernateUtil;

public class BookDAO {

//	craete logic 
    public Long saveBook(Book book) {
        Transaction tx = null;
        Long id = null;

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            id = (Long) session.save(book);
            tx.commit();
        } catch (Exception e) {
            if (tx !=null) tx.rollback();
            throw e;
        }

        return id;
    }

    // all fetching data
    public List<Book> getAllBooks() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("from Book", Book.class).list();
        }
    }

    // fetching by using id
    public Book getBookById(long id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.get(Book.class, id);
        }
    }

    //updating entry
    public void updateBookPrice(long id, double newPrice) {
        Transaction tx = null;

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();

            Book book = session.get(Book.class, id);
            if (book == null) {
                throw new IllegalArgumentException("Book not found");
            }

            book.setBookPrice(newPrice);
            session.update(book);

            tx.commit();
        } catch (Exception e) {
            if (tx!=null) tx.rollback();
            throw e;
        }
    }

    // delette
    public void deleteBook(long id) {
        Transaction tx = null;

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();

            Book book = session.get(Book.class, id);
            if (book == null) {
                throw new IllegalArgumentException("Book not found");
            }

            session.delete(book);

            tx.commit();
        } catch (Exception e) {
            if (tx!=null) tx.rollback();
            throw e;
        }
    }
}