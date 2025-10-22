package app.ecommerce;

import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
//import java.util.LinkedList;
//import java.util.LinkedList;
import java.util.Scanner;

//view products, add to cart, remove, view cart, and checkout.
public class CustomerLogic extends Logic {
	Scanner sc = new Scanner(System.in);
	CartLogic cartObj = new CartLogic();

	public void customerHandler() throws FileNotFoundException, IOException {
		int customerChoice;
		do {
			System.out.println("1.View Products \n 2.Add to Cart \n 3.Remove from cart \n 4.View Cart \n 5.Checkout");
			System.out.println("Make a choice..");
			customerChoice = sc.nextInt();
			switch (customerChoice) {
			case 1: {
				System.out.println("View Products");
				int customerProductSelect;
				do {
					System.out.println(
							"1.View Mobiles \n 2.View Laptops \n 3.View Tshirts \n 4. View all available products \n 5.Exit");
					customerProductSelect = sc.nextInt();
					switch (customerProductSelect) {
					case 1: {

						System.out.println("Showing mobiles");
						displayMobiles();
					}
						break;
					case 2: {
						System.out.println("Showing laptops");
						displayLaptops();
					}
						break;
					case 3: {
						System.out.println("Showing Tshirts");
						displayTshirts();
					}
						break;
					case 4: {
						System.out.println("displaying all products available.");
						displayAllProducts();
					}
					case 5: {
//						addLaptop();
					}
						break;

					default:
						System.out.println("Invalid choice!!");

					}

				} while (customerProductSelect != 5);
			}
				break;
			case 2: {
				System.out.println("Enter the product id which you want to add tocart:");
				int prodId = sc.nextInt();
				cartObj.addToCart(indexOfProduct(prodId));

				System.out.println("Added to cart");

			}
				break;

			case 3: {
				System.out.println("Enter the product id which you want to remove from cart:");
				int prodId = sc.nextInt();
				cartObj.removeFromCart(indexOfProduct(prodId));
				System.out.println("Deleted  Product from cart");
			}
				break;
			case 4: {
				for(Products prod: cartObj.cart) {
				System.out.println(prod);
				}
			}
				break;
			case 5: {
				try(ObjectOutputStream	cartObj = new ObjectOutputStream(new FileOutputStream("orders.txt"))){
//					cartObj.writeObject("");
					cartObj.writeObject(CartLogic.cart);
				}
				System.out.println(
						"Checking out!! \n ========================Welcome to billing Window:=================");
				System.out.println(cartObj.cart);
				System.out.println("Your Total bill: " + cartObj.totalBill());
			}
				break;

			default:
				System.out.println("Invalid choice!!");

			}
		} while (customerChoice != 5);
	}

}
