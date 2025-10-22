package app.ecommerce;


import java.util.LinkedList;
import java.util.Scanner;

public class Logic {
	Scanner sc = new Scanner(System.in);
	protected static LinkedList<Products> listOfObjects = new LinkedList<>();
	
	
	public int indexOfProduct(int prodId) {
		
		int index = 0;
		for (Products prod : listOfObjects) {
			if (prod.getProductId() == prodId) {
				index = listOfObjects.indexOf(prod);
			}
		}
		return index;
	}

	public void displayLaptops() {
		try {
			for (Products prod : listOfObjects) {
				if (prod instanceof Laptop) {
					System.out.println(prod);
				}
			}
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	public void displayMobiles() {

		try {
			for (Products prod : listOfObjects) {
				if (prod instanceof Mobile) {
					System.out.println(prod);
				}
			}
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

	public void displayTshirts() {
		try {
			for (Products prod : listOfObjects) {
				if (prod instanceof Tshirt) {
					System.out.println(prod);
				}
			}
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	public void displayAllProducts() {
		for (Products prod : listOfObjects) {
			System.out.println(prod);
		}
	}

	
}
