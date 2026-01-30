package com.kodnest.product_management_system;

import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class HibernateApp {
	Scanner sc = new Scanner(System.in);
	
	SessionFactory factory;
	
	public HibernateApp() {
		factory = new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();
	}
	
	public void addProduct() {
		System.out.println("Enter name, price, stock, description, imageurl");
		Product product = new Product(sc.next(), sc.nextInt(),sc.nextInt(),sc.next(),sc.next());
		Session session = factory.openSession();
		Transaction transaction = session.beginTransaction();
		session.persist(product);
		transaction.commit();
		session.close();
	}
	
	public void getProductByID() {
		System.out.println("Enter id to retrive"); 
		int pid = sc.nextInt();
		Session session = factory.openSession();
		Transaction transaction = session.beginTransaction();
		Product product = session.get(Product.class, pid);
		if(product != null) {
			System.out.println(product);
		}
		else {
			System.out.println("Enter valid product id");
		}
		transaction.commit();
		session.close();
		
	}
	
	public void deleteProduct() {
		System.out.println("Enter id to delete"); 
		int pid = sc.nextInt();
		Session session = factory.openSession();
		Transaction transaction = session.beginTransaction();
		Product product = session.get(Product.class, pid);
		if(product != null) {
			session.remove(product);
		}
		else {
			System.out.println("Enter valid product id");
		}
		transaction.commit();
		session.close();
	}
	
	public void updateProduct() {
		System.out.println("Enter id to update");
		int pid = sc.nextInt();
		Session session = factory.openSession();
		Transaction transaction = session.beginTransaction();
		Product product = session.get(Product.class, pid);
		if(product != null) {
			while(true) {
				System.out.println("Press 1 to update name");
				System.out.println("Press 2 to update price");
				System.out.println("Press 3 to update stock");
				System.out.println("Press 4 to update description");
				System.out.println("Press 5 to update imageurl");
				System.out.println("Press 6 to update and close");
				
				int choice = sc.nextInt();
				
				if(choice == 6) {
					break;
				}
				
				switch (choice) {
				case 1:
					System.out.println("Enter name to update");
					product.setName(sc.next());
					break;
		
				case 2:
					System.out.println("Enter price to update");
					product.setPrice(sc.nextInt());
					break;
				
				case 3:
					System.out.println("Enter stock to update");
					product.setStock(sc.nextInt());
					break;
					
				case 4:
					System.out.println("Enter description to update");
					product.setDescription(sc.next());
					break;
				case 5:
					System.out.println("Enter imageurl to update");
					product.setImageUrl(sc.next());
					break;
				}
					
			}
			session.persist(product);
			
		}
		else {
			System.out.println("Enter valid product id");
		}
		transaction.commit();
		session.close();
	}
	
	public void resourceClean() {
		factory.close();
		sc.close();
	}

}
