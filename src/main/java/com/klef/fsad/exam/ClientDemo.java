package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class ClientDemo 
{
	public static void main(String[] args) 
	{
		Configuration cfg = new Configuration();
		cfg.configure("hibernate.cfg.xml");
		
		SessionFactory sf = cfg.buildSessionFactory();
		Session session = sf.openSession();
		
		Transaction tx = session.beginTransaction();
		
		Course c = new Course();
		c.setName("Java Programming");
		c.setDescription("Core Java Course");
		c.setDate("10-03-2026");
		c.setStatus("Active");
		
		session.save(c);
		
		tx.commit();
		
		System.out.println("Course Inserted Successfully");
		
		
		Course course = session.get(Course.class, 1);
		
		System.out.println("Course Details:");
		System.out.println("ID: " + course.getId());
		System.out.println("Name: " + course.getName());
		System.out.println("Description: " + course.getDescription());
		System.out.println("Date: " + course.getDate());
		System.out.println("Status: " + course.getStatus());
		
		session.close();
		sf.close();
	}
}