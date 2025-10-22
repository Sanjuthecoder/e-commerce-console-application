package app.ecommerce;

public class Laptop extends Products {

	// Processor: i5, RAM: 16GB, Screen: 15.6 inch
	private String processor;
	private int lRAM;
	private double screen;

	public Laptop(int productId, String productName, double productPrice, int productStock, String processor, int lRAM,
			double screen) {
		super(productId, productName, productPrice, productStock);
		this.processor = processor;
		this.lRAM = lRAM;
		this.screen = screen;
	}

	public String getProcessor() {
		return processor;
	}

	public void setProcessor(String processor) {
		this.processor = processor;
	}

	public int getlRAM() {
		return lRAM;
	}

	public void setlRAM(int lRAM) {
		this.lRAM = lRAM;
	}

	public double getScreen() {
		return screen;
	}

	public void setScreen(double screen) {
		this.screen = screen;
	}

	// giving abstract mthd definition
	@Override
	public double discountedPrice() {
		return getProductPrice() - getProductPrice()*0.15;
	}

	@Override
	public String toString() {
		return super.toString() + "Laptop [processor=" + processor + ", lRAM=" + lRAM + "GB, screen=" + screen
				+ "inches, discountedPrice()=" + discountedPrice() + "]";
	}
}
