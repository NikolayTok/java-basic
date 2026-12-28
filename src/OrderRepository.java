public class OrderRepository {
    public void save(String customerEmail, double total) {
        System.out.println("Saved order: " + customerEmail + ", total " + total);
    }
}
