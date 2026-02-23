package com.weekendtask2.util;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class HibernateUtil {

	public static final SessionFactory sessionfactory = new Configuration().configure().buildSessionFactory();

	public static SessionFactory getSessionFactory() {
		return sessionfactory;
	}
}
