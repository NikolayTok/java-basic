public class Warmup6 {
	public static void main(String[] args) {
		OrderProcessor orderProcessor = new OrderProcessor(new OrderRepository(), new PriceCalculator(), new OrderValidator(), new EmailNotifier(""));
		orderProcessor.process("tok@gmail.com", 50, 3);
	}
}
