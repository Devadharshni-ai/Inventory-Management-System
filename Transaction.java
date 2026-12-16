import java.time.LocalDate;

public class Transaction {
    private final String transactionID;
    private final Product product;
    private final String type;
    private final int quantity;
    private final LocalDate date;
    private final double totalAmount;

    public Transaction(String transactionID, Product product, String type,
                       int quantity, LocalDate date) {
        this.transactionID = transactionID;
        this.product = product;
        this.type = type;
        this.quantity = quantity;
        this.date = date;
        this.totalAmount = product.getPrice() * quantity;
    }

    public void displayTransactionDetails() {
        System.out.printf("Transaction: %s | Product: %s | Type: %s | Quantity: %d | Date: %s | Total: %.2f%n",
                transactionID, product.getName(), type, quantity, date, totalAmount);
    }
}
