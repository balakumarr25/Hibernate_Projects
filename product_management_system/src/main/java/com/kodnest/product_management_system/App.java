package com.kodnest.product_management_system;

import java.util.Scanner;


/**
 * Hello world!
 */
public class App {
    public static void main(String[] args) {
    	
    	HibernateApp app = new HibernateApp();
    	Scanner sc = new Scanner(System.in);
    	
    	while(true) {
    		System.out.println("Press 1 to add product");
    		System.out.println("Press 2 to get product");
    		System.out.println("Press 3 to delete product");
    		System.out.println("Press 4 to update product");
    		
    		int choice = sc.nextInt();
    		
    		switch(choice) {
    		case 1:
    			app.addProduct();
    			break;
    
    		case 2:
    			app.getProductByID();
    			break;
    		case 3:
    			app.deleteProduct();
    			break;
    		case 4:
    			app.updateProduct();
    			break;
    		default:
    			app.resourceClean();
    			sc.close();
    			return;
    		}
    	}
    }
}
