package app.ecommerce;

import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
//import java.util.ArrayList;
import java.util.Scanner;

public class AdminLogic extends Logic {
	Scanner sc = new Scanner(System.in);
	AdminProductsEntry admEnter = new AdminProductsEntry();
	public void adminHandler() throws IOException,FileNotFoundException {
		int adminChoice;
		do {
			System.out.println(
					"1.Add Product \n 2.Update Product \n 3.Delete Product \n 4.View Products \n 5.Save Products \n 6.Exit");
			System.out.println("Make a choice..");
			adminChoice = sc.nextInt();
			switch (adminChoice) {
			case 1: {
				System.out.println("ADD Product");
				// later loop
				int adminProductSelect;
				System.out.println("1.Add Mobile \n 2.Add Laptop \n 3.Add Tshirt \n 4.Exit");
				adminProductSelect = sc.nextInt();
				switch (adminProductSelect) {
				case 1: {
					listOfObjects.add(admEnter.addMobile(admEnter.primaryProductDetails()));
					System.out.println("Mobile Added");

				}
					break;
				case 2: {
					listOfObjects.add(admEnter.addLaptop(admEnter.primaryProductDetails()));
					System.out.println("Laptop Added");
				}
					break;
				case 3: {
					listOfObjects.add(admEnter.addTshirt(admEnter.primaryProductDetails()));
					System.out.println("Tshirt Added");

				}
					break;
				case 4: {
//					addLaptop();
				}
					break;
				default:
					System.out.println("Invalid choice!!");

				}
			}
				break;
			case 2: {
				System.out.println("Product Updattion window ");
				displayAllProducts();
				System.out.println("Enter the product id of whose you want to update:");
				int prodId = sc.nextInt();
				System.out.println("Enter Product type: ");
				String prodType = sc.next();
				System.out.println("");
				if (prodType.equalsIgnoreCase("Laptop")) {
					listOfObjects.set(indexOfProduct(prodId), admEnter.addLaptop(admEnter.primaryProductDetails()));
				} else if (prodType.equalsIgnoreCase("Mobile")) {
					listOfObjects.set(indexOfProduct(prodId), admEnter.addMobile(admEnter.primaryProductDetails()));
				} else if (prodType.equalsIgnoreCase("Tshirt")){
					listOfObjects.set(indexOfProduct(prodId), admEnter.addTshirt(admEnter.primaryProductDetails()));
				}

			}
				break;

			case 3: {
				System.out.println("Enter product id of the product need to be deleted");
				int prodId = sc.nextInt();
				listOfObjects.remove(indexOfProduct(prodId));
				System.out.println("Deleted  Product at index" + indexOfProduct(prodId));
			}
				break;
			case 4: {
				displayAllProducts();
			}
				break;
			case 5: {
				System.out.println("Save Product");
				try(ObjectOutputStream products = new ObjectOutputStream(new FileOutputStream("products.txt"))){
					for(Products pro : listOfObjects) {
					products.writeObject(pro);
					}
				}
			}
				break;
			default:
				System.out.println("Invalid choice!!");

			}
		} while (adminChoice != 6);
	}

	
}
