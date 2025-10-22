package app.ecommerce;

import java.io.EOFException;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
//import java.util.LinkedList;
import java.util.Scanner;

public class Entry {
	// bcz its an checked exception we need to refer it through throws
	public static void main(String[] args) throws IOException,FileNotFoundException, ClassNotFoundException {
		try(ObjectInputStream readProducts = new ObjectInputStream(new FileInputStream("products.txt"))){
			while(true) {
				try {
					Logic.listOfObjects.add((Products) readProducts.readObject());
				} catch (EOFException e) {
					break;
				} 
			}
			
		}
		Scanner sc = new Scanner(System.in);
		AdminLogic admLogic = new AdminLogic();
		CustomerLogic custLogic = new CustomerLogic();
		int userLogin;
		
		do {
			
			System.out.println("================================My Shop================================");
			System.out.println("1.Admin \n 2.Customer \n 3.EXIT");
			System.out.println("Make a choice:");
			userLogin = sc.nextInt();

			switch (userLogin) {
			case 1: {
				String username = "Sanjay Sharma";
				String password = "1234";
				System.out.println("Enter username:");
				// to clear buffer
				sc.nextLine();
				String usrname= sc.nextLine();
				System.out.println("Enter password:");
				String usrpswd= sc.next();
				if(usrname.equals(username) && usrpswd.equals(password)) {
					System.out.println("Admin logged in!!");
					admLogic.adminHandler();
				}
				else {
					System.out.println("Invalid username or password");
					break;
				}
				
				
				System.out.println("Logout? Y/N");
				String logoutClearance;
				logoutClearance = sc.next();
				if (logoutClearance.equalsIgnoreCase("Y")) {
					System.out.println("Logged Out!! \n Thank you!!");
				
				//just to be sure if the admin forget to save the changes made.. will auto save
				try(ObjectOutputStream products = new ObjectOutputStream(new FileOutputStream("products.txt"))){
					for(Products pro : Logic.listOfObjects) {
					products.writeObject(pro);
					}
			}
				}
			}
				break;
			case 2: {
//				String customerName = sc.nextLine();
				System.out.println("Customer logged in!!");
//				custLogic.displayAllProducts();
				System.out.println("Welcome to my shop.. \n dont forget to get your cart with you..");
				custLogic.customerHandler();
				System.out.println("Logout? Y/N");
				String logoutClearance;
				logoutClearance = sc.next();
				if (logoutClearance.equalsIgnoreCase("Y")) {
					System.out.println("Thank you for visiting MyShop! \n Have a great!! ");
				}
			}
				break;
			case 3: {
				System.out.println("Thankyou for visiting us!! \n Logging out..");
			}
				break;
			default:
				System.out.println("Invalid choice!!");
			}

			/*
			 * CART ITEMS: Product ID: 101 Name: Samsung Galaxy Price: n25000.0 Stock: 10
			 * Brand: Samsung, RAM: 8GB, Storage: 128GB
			 */
//		Products prod = new Mobile(101,"Samsung Galaxy",25000,10,"Samsung","8GB","128GB");
//		System.out.println(prod);
//		
		} while (userLogin != 3);
	
		sc.close();}

}
