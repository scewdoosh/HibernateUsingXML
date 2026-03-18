package com.cosanostra.app;

import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.cosanostra.model.Student;

public class LaunchStandardApp {

	public static void main(String[] args) {
		Configuration config = null;
		SessionFactory sf = null;
		Session session = null;
		Transaction trans = null;
		
		
		config = new Configuration();
		config.configure();
		
		sf = config.buildSessionFactory();
		session = sf.openSession();
		
		Student std = new Student();
		std.setSid(2);
		std.setsName("Lewis");
		std.setsCity("Stevenage");
		try {
			
			trans = session.beginTransaction();
			session.persist(std);
			
		}catch(HibernateException e) {
			e.printStackTrace();
		}finally {
			if(session != null) {
				
				trans.commit();
				
			}else {
				trans.rollback();
			}
			session.clear();
			sf.close();
		}
		
	}

}
