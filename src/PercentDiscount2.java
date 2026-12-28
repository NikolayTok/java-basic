public class PercentDiscount2 implements Discount{
	private double percent;

	public PercentDiscount2(double percent) {
		this.percent = percent;
	}

	@Override
	public double apply(double price) {
		return price - ((percent / 100) * price) ;
	}
}
