package app.ecommerce;

public class Mobile extends Products {
	private String brand;
	private int mRAM;
	private int storage;

	public Mobile(int productId, String productName, double productPrice, int productStock, String brand, int mRAM,
			int storage) {
		super(productId, productName, productPrice, productStock);
		this.brand = brand;
		this.mRAM = mRAM;
		this.storage = storage;
	}

	public int getMram() {
		return mRAM;
	}

	public void setMram(int mRAM) {
		this.mRAM = mRAM;
	}

	public String getBrand() {
		return brand;
	}

	public void setBrand(String brand) {
		this.brand = brand;
	}

	public int getStorage() {
		return storage;
	}

	public void setStorage(int storage) {
		this.storage = storage;
	}

	@Override
	public String toString() {
		return super.toString() + "Mobile [brand=" + brand + ", RAM=" + mRAM + "GB, storage=" + storage +  "GB, discountedPrice()="
				+ discountedPrice() + "]";
	}
	//giving abstract mthd definition
	@Override
	public double discountedPrice() {
		return getProductPrice() - getProductPrice()*.10;
	}

}
