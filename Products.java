package app.ecommerce;

import java.io.Serializable;

public abstract class Products implements Serializable {
	// data fields
	private int productId;
	private String productName;
	private double productPrice;
	private int productStock;

	// constructor
	public Products(int productId, String productName, double productPrice, int productStock) {
		super();
		this.productId = productId;
		this.productName = productName;
		this.productPrice = productPrice;
		this.productStock = productStock;
	}

	// abstract mths
//	public abstract void displayProductInfo();
	public abstract double discountedPrice();

	// modifiers and accessors
	public int getProductId() {
		return productId;
	}

	@Override
	public String toString() {
		return "Products [productId=" + productId + ", productName=" + productName + ", productPrice=" + productPrice
				+ ", productStock=" + productStock + "]";
	}

	public void setProductId(int productId) {
		this.productId = productId;
	}

	public String getProductName() {
		return productName;
	}

	public void setProductName(String productName) {
		this.productName = productName;
	}

	public double getProductPrice() {
		return productPrice;
	}

	public void setProductPrice(double productPrice) {
		this.productPrice = productPrice;
	}

	public int getProductStock() {
		return productStock;
	}

	public void setProductStock(int productStock) {
		this.productStock = productStock;
	}
}
