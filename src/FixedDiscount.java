public class FixedDiscount implements Discount {
	private double percent;

	public FixedDiscount(double percent) {
		this.percent = percent;
	}

	@Override
	public double apply(double price) {
		return price - percent;
	}
}
