package util;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class Singleton {
	
	private static SessionFactory sessionFactory;
	
	private Singleton() {
		
	}
	
	public static SessionFactory getSessionFactory() {
		
		if(sessionFactory == null) {
			sessionFactory = new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();
			System.out.println("SessionFactory Created :) ");
		}
		return sessionFactory;
		
	}

}
