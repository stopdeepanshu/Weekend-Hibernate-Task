package com.weekendfirsttask.util;

import org.hibernate.cfg.Configuration;
import org.hibernate.SessionFactory;

public class HibernateUtil {

	public static final SessionFactory sessionfactory = new Configuration().configure().buildSessionFactory();

	// Configuration(): hibernate configuration object bnata hai
	// configure(): hibernate.cfg.xml file read krta hai
	// buildSessionFactory(): SessionFactory create krta hai.

	public static SessionFactory getSessionFactory() {
		return sessionfactory;
	}

	public static void shutdown() {
		getSessionFactory().close();
	}
}
