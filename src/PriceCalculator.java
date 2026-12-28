public class PriceCalculator {

    public double calculate(double price, int quantity) {
        double total = price * quantity;
        if (total > 100) {
            total = total * 0.9;
        }
        return total;
    }
}
