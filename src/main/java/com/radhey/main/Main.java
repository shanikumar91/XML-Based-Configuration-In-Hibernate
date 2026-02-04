package com.radhey.main;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.radhey.entity.Employee;

public class Main {
	public static Session getSession() {
//		Configuration cfg = new Configuration();
//		cfg.configure("hibernate.cfg.xml");
//		SessionFactory sessionFactory = cfg.buildSessionFactory();
//		return sessionFactory.openSession();
		
		
//		Method Chaining
//		Configuration cfg = new Configuration().configure("hibernate.cfg.xml");
//		SessionFactory sessionFactory = cfg.buildSessionFactory();
//		return sessionFactory.openSession();
		
		return new Configuration().configure("hibernate.cfg.xml").buildSessionFactory().openSession();
	}
	
	public static void main(String[] args) {
		System.out.println("Hare Krishna");
		Employee emp = new Employee("Gopal","male",200000);
//		Configuration cfg = new Configuration();
//		cfg.configure("hibernate.cfg.xml");
//		SessionFactory sessionFactory = cfg.buildSessionFactory();
//		Session session = sessionFactory.openSession();
//		Transaction transaction = session.beginTransaction();
//		session.persist(emp);
//		transaction.commit();
		
		Session session = getSession();
		Transaction transaction = session.beginTransaction();
		session.persist(emp);
		transaction.commit();
		
		
		
		System.out.println("Hare Ram");
	}

}
