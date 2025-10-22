package app.ecommerce;

import java.util.ArrayList;
import java.util.Scanner;

public class AdminProductsEntry {
		Scanner sc = new Scanner(System.in);
	// method to get rid of repeated inputs
		public ArrayList<Object> primaryProductDetails() {
			ArrayList<Object> prodDetails = new ArrayList<>();
			int productId;
			String productName;
			double productPrice;
			int productStock;
			System.out.println("Enter productId:");
			productId = sc.nextInt();
			prodDetails.add(productId);
			System.out.println("Enter product name(mobile/laptop/Tshirt):");
			productName = sc.next();
			prodDetails.add(productName);
			System.out.println("Enter product price:");
			productPrice = sc.nextDouble();
			prodDetails.add(productPrice);
			System.out.println("Enter product in stock:");
			productStock = sc.nextInt();
			prodDetails.add(productStock);
			return prodDetails;
		}

//		method to add mobile
		public Mobile addMobile(ArrayList<Object> lst) {
			String mobileBrand;
			int mobileRAM;
			int mobileStorage;
			System.out.println("Enter mobile brand:");
			mobileBrand = sc.next();
			System.out.println("Enter mobile RAM(in GB):");
			mobileRAM = sc.nextInt();
			System.out.println("Enter mobile storage(in GB):");
			mobileStorage = sc.nextInt();
			return new Mobile((int) lst.get(0), (String) lst.get(1), (double) lst.get(2), (int) lst.get(3), mobileBrand,
					mobileRAM, mobileStorage);

		}

//		method to laptop
		public Laptop addLaptop(ArrayList<Object> lst) {
			String laptopProcessor;
			int laptopRAM;
			double laptopScreen;
			System.out.println("Enter laptop processor(in GB):");
			laptopProcessor = sc.next();
			System.out.println("Enter laptop RAM(in GB):");
			laptopRAM = sc.nextInt();
			System.out.println("Enter laptop Screen(in inches):");
			laptopScreen = sc.nextDouble();

			return new Laptop((int) lst.get(0), (String) lst.get(1), (double) lst.get(2), (int) lst.get(3), laptopProcessor,
					laptopRAM, laptopScreen);

		}

	//  method toadd tshirt
		public Tshirt addTshirt(ArrayList<Object> lst) {
			char tShirtSize;
			String tShirtMaterial;
			System.out.println("Enter tShirt size:");
			tShirtSize = sc.next().charAt(0);
			System.out.println("Enter tShirt material:");
			tShirtMaterial = sc.next();
			return new Tshirt((int) lst.get(0), (String) lst.get(1), (double) lst.get(2), (int) lst.get(3), tShirtSize,
					tShirtMaterial);
		}
}
