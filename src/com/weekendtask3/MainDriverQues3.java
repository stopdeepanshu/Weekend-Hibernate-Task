package com.weekendtask3;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.time.LocalDateTime;
import java.util.Scanner;
import org.hibernate.Session;
import org.hibernate.Transaction;

import com.weekendtask3.util.HibernateUtil;

public class MainDriverQues3 {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter Product Id:");
		int prodId = sc.nextInt();

		System.out.println("Enter Quantity:");
		int quantity = sc.nextInt();

		Session session = HibernateUtil.getSessionFactory().openSession();
		Transaction tx = session.beginTransaction();

		try {

			Connection con = session.doReturningWork(c -> c);

			PreparedStatement checkDuplicate = con
					.prepareStatement("select order_time from orders where prod_id=? order by order_time desc limit 1");

			checkDuplicate.setInt(1, prodId);
			ResultSet rsDuplicate = checkDuplicate.executeQuery();

			if (rsDuplicate.next()) {

				LocalDateTime lastOrderTime = rsDuplicate.getTimestamp("order_time").toLocalDateTime();

				LocalDateTime now = LocalDateTime.now();

				if (lastOrderTime.plusMinutes(5).isAfter(now)) {
					System.out.println("Duplicate order within 5 minutes is not allowed.");
					tx.rollback();
					session.close();
					return;
				}
			}

			PreparedStatement ps1 = con.prepareStatement("select stock from product where prod_id=?");

			ps1.setInt(1, prodId);
			ResultSet rs = ps1.executeQuery();

			if (!rs.next()) {
				System.out.println("Product not found");
				tx.rollback();
				session.close();
				return;
			}

			int stock = rs.getInt("stock");

			if (stock < quantity) {
				System.out.println("Insufficient stock");
				tx.rollback();
				session.close();
				return;
			}
			
			PreparedStatement ps2 = con.prepareStatement("update product set stock=stock-? where prod_id=?");

			ps2.setInt(1, quantity);
			ps2.setInt(2, prodId);
			ps2.executeUpdate();

			PreparedStatement ps3 = con
					.prepareStatement("insert into orders(prod_id, quantity, order_time) values(?,?,?)");

			ps3.setInt(1, prodId);
			ps3.setInt(2, quantity);
			ps3.setTimestamp(3, java.sql.Timestamp.valueOf(LocalDateTime.now()));

			ps3.executeUpdate();

			tx.commit();
			System.out.println("Order placed successfully");

		} catch (Exception e) {
			tx.rollback();
			System.out.println("Something went wrong");
		}

		session.close();
		sc.close();
	}
}
