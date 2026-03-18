package com.cosanostra.app;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.cosanostra.model.Student;


public class LaunchFirstApp {

	public static void main(String[] args) {
		//Step 1: Configuration Object
		Configuration config = new Configuration();
		
		//Step 2: configure hibernate.cfg.xml file to Configuration Object
		config.configure();
		//if file name is other than hibernate.cfg.xml you have to specify it
		
		//Step 3: Create SessionFactory Object
		SessionFactory sf = config.buildSessionFactory();
		
		//Step 4: Get the Session Object from the SessionFactory
		Session session = sf.openSession();
		
		//Step 5: Begin the transaction with Session
		Transaction transaction = session.beginTransaction();
		
		Student student = new Student();
		student.setSid(1);
		student.setsName("Charles");
		student.setsCity("Monte Carlo");
		
		
		//Step 6: Perform Operation
		session.persist(student);
		
		//Step 7 Performing Transaction operation
		transaction.commit();
		
		//Step 8 Close the Session
		session.close();
	}

}
