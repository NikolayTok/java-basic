public class OrderProcessorDemo {
    public static void main(String[] args) {
        OrderProcessor orderProcessor = new OrderProcessor(new OrderRepository(), new PriceCalculator(), new OrderValidator(),new EmailNotifier(""));
        orderProcessor.process("tok@gmail.com", 300,20);
        orderProcessor.process("tok@gmail.com", 300,0);
    }
}
