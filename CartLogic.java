package app.ecommerce;

import java.util.LinkedList;

//import java.util.LinkedList;
//import java.util.Scanner;

public class CartLogic extends Logic {

	static LinkedList<Products> cart = new LinkedList<>();

//	public void cartHandler() {
//
//	}

	public void addToCart(int index) {
		cart.add(listOfObjects.get(index));
	}

	public void removeFromCart(int index) {
		cart.remove(listOfObjects.get(index));
	}

	public double totalBill() {
		double totalBill = 0;
		for (Products prod : cart) {
			totalBill += prod.discountedPrice();
		}
		return totalBill;
	}
}
