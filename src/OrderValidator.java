public class OrderValidator {
    public void validate(int quantity) {
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be positive");
        }
    }

    public void validate( String customerEmail) {
        if(customerEmail.isEmpty()){
            throw new IllegalArgumentException("customerEmail is empty");
        }
    }

    public void validate(double total) {
        if(total == 0){
            throw new IllegalArgumentException("No total price");
        }
    }
}
