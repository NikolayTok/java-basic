public class PercentDiscount implements Discount {
	private double percent;

	public PercentDiscount(double percent) {
		this.percent = percent;
	}

	@Override
	public double apply(double price) {
		return price - (price * (percent / 100));
	}
}
