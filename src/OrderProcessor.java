public class OrderProcessor {
    private final OrderRepository orderRepository;
    private final PriceCalculator priceCalculator;
    private final OrderValidator orderValidator;
    private final EmailNotifier emailNotifier;

    public OrderProcessor (OrderRepository orderRepository, PriceCalculator priceCalculator, OrderValidator orderValidator, EmailNotifier emailNotifier) {
        this.emailNotifier = emailNotifier;
        this.orderRepository = orderRepository;
        this.orderValidator = orderValidator;
        this.priceCalculator = priceCalculator;
    }

    public void process(String customerEmail, double price, int quantity) {
        orderValidator.validate(customerEmail);
        orderValidator.validate(price);
        orderValidator.validate(quantity);

        double total = priceCalculator.calculate(price, quantity);
        orderRepository.save(customerEmail, total);

        emailNotifier.send(customerEmail, total);
    }
}
