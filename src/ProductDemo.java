public class ProductDemo {
	public static void main(String[] args) {
		Product product1 = new Product(354.75, 4, "POPA");
		Product product2 = new Product(354.75, 0, "POPA2");
		System.out.println(product1.productName + ": " + product1.price + " count: " + product1.count);
		System.out.println("is in stock: " + product1.isInStock());
		System.out.println("total price is: " + product1.totalPrice());
		System.out.println("////////");
		System.out.println(product2.productName + ": " + product2.price + " count: " + product2.count);
		System.out.println("is in stock: " + product2.isInStock());
		System.out.println("total price is: " + product2.totalPrice());
	}
}
