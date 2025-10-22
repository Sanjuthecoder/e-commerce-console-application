package app.ecommerce;

public class Tshirt extends Products {
	private char size;
	private String material;

	public Tshirt(int productId, String productName, double productPrice, int productStock, char size,
			String material) {
		super(productId, productName, productPrice, productStock);
		this.size = size;
		this.material = material;
	}

//getters and setters
	public char getSize() {
		return size;
	}

	public void setSize(char size) {
		this.size = size;
	}

	public String getMaterial() {
		return material;
	}

	public void setMaterial(String material) {
		this.material = material;
	}

	// override toString to get the fields
	@Override
	public String toString() {
		return super.toString()+"Tshirt [size=" + size + ", material=" + material + ", discountedPrice()=" + discountedPrice() + "]";
	}

	// giving abstract mthd definition
	@Override
	public double discountedPrice() {
		return getProductPrice() - getProductPrice()*0.05;
	}

	

}
