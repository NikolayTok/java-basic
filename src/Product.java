public class Product {
	double price;
	int count;
	String productName;

	public Product(double price, int count, String productName) {
		this.price = price;
		this.count = count;
		this.productName = productName;
	}

	public boolean isInStock() {
		return count > 0;
	}

	public double totalPrice() {
		return count * price;
	}
}
