public class DiscountDemo {
	public static void main(String[] args) {
		Discount discount = new PercentDiscount(10);
		Discount discount2 = new FixedDiscount(99);
		Discount discount3 = new PercentDiscount2(15);

		System.out.println(discount.apply(200));
		System.out.println(discount2.apply(200));
		System.out.println(discount3.apply(200));
	}
}
