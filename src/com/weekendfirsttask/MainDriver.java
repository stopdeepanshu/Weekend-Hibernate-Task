package com.weekendfirsttask;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.SelectionQuery;

import com.weekendfirsttask.entity.Book;
import com.weekendfirsttask.util.HibernateUtil;

public class MainDriver {

	public static void main(String[] args) {
		Session session = HibernateUtil.getSessionFactory().openSession();
		Transaction transaction = session.beginTransaction();// transaction mtlb session ke support me transaction mtlb
																// communication krna DB se.

//===============================================INSERT============================================
		//book-1
		Book book1 = new Book();

		book1.setBookTitle("Java Guide");
		book1.setBookAuthor("James Goslin");
		book1.setBookPrice(999.0);

		session.persist(book1);
		//book-2
		Book book2 = new Book();
		
		book2.setBookTitle("How to cook");
		book2.setBookAuthor("Mrs. xyz");
		book2.setBookPrice(99.0);
		
		session.persist(book2);

	

//=================================================FETCH============================================

		SelectionQuery<Book> selectionquery = session.createSelectionQuery("from Book", Book.class);

		List<Book> result = selectionquery.getResultList();

		for (Book p : result) {
			System.out.println("Book ID: " + p.getBookId() + " Book Title: " + p.getBookTitle() + " Book Author: "
					+ p.getBookAuthor() + " Book Price: " + p.getBookPrice());
		}
//=================================================FETCH BY ID============================================
		
		Book book= session.createSelectionQuery("from Book where bookId= :id", Book.class).setParameter("id",1).uniqueResult();
		
		System.out.println("The Book Title for the given ID is : "+book.getBookTitle()+".");

//=================================================DELETE BY ID============================================
		
		int rows=session.createMutationQuery("delete from Book where bookId= :id").setParameter("id", 18).executeUpdate();
		System.out.println(rows>0?"Deleted succesfully.":"Unable to delete.");
		
//=================================================UPDATE BY ID============================================
		
		int updatingRows=session.createMutationQuery("update Book set bookPrice= :newPrice where bookId= :id").setParameter("newPrice", 1499.0).setParameter("id", 8).executeUpdate();
		System.out.println(updatingRows>0?"Amount Updated succesfully.":"Unable to update.");
		
		
		
		transaction.commit();
		
	}
}
