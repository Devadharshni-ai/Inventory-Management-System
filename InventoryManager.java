import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class InventoryManager {
    private final List<Product> products = new ArrayList<>();
    private final List<Supplier> suppliers = new ArrayList<>();
    private final List<Transaction> transactions = new ArrayList<>();

    public boolean addProduct(Product product) {
        if (getProductById(product.getProductID()) != null) return false;
        products.add(product);
        return true;
    }

    public boolean addSupplier(Supplier supplier) {
        if (getSupplierById(supplier.getSupplierID()) != null) return false;
        suppliers.add(supplier);
        return true;
    }

    public Product getProductById(String id) {
        for (Product product : products) {
            if (product.getProductID().equalsIgnoreCase(id)) return product;
        }
        return null;
    }

    public Supplier getSupplierById(String id) {
        for (Supplier supplier : suppliers) {
            if (supplier.getSupplierID().equalsIgnoreCase(id)) return supplier;
        }
        return null;
    }

    public void recordPurchase(Product product, int quantity, Supplier supplier) {
        if (quantity <= 0) {
            System.out.println("Quantity must be greater than zero.");
            return;
        }
        product.updateStock(quantity);
        transactions.add(new Transaction(UUID.randomUUID().toString(),
                product, "Purchase", quantity, LocalDate.now()));
        System.out.println("Purchase recorded successfully for supplier " + supplier.getName() + ".");
    }

    public void recordSale(Product product, int quantity) {
        if (quantity <= 0) {
            System.out.println("Quantity must be greater than zero.");
            return;
        }
        if (product.getStockQuantity() < quantity) {
            System.out.println("Insufficient stock! Available quantity: " + product.getStockQuantity());
            return;
        }
        product.updateStock(-quantity);
        transactions.add(new Transaction(UUID.randomUUID().toString(),
                product, "Sale", quantity, LocalDate.now()));
        System.out.println("Sale recorded successfully!");
    }

    public void listAllProducts() {
        System.out.println("\\n---- Product List ----");
        if (products.isEmpty()) {
            System.out.println("No products found.");
            return;
        }
        for (Product product : products) product.displayProductDetails();
    }

    public void listAllSuppliers() {
        System.out.println("\\n---- Supplier List ----");
        if (suppliers.isEmpty()) {
            System.out.println("No suppliers found.");
            return;
        }
        for (Supplier supplier : suppliers) supplier.displaySupplierDetails();
    }

    public void listTransactions() {
        System.out.println("\\n---- Transaction History ----");
        if (transactions.isEmpty()) {
            System.out.println("No transactions found.");
            return;
        }
        for (Transaction transaction : transactions) transaction.displayTransactionDetails();
    }

    public void generateLowStockReport() {
        System.out.println("\\n---- Low Stock Report ----");
        boolean found = false;
        for (Product product : products) {
            if (product.getStockQuantity() <= product.getReorderLevel()) {
                product.displayProductDetails();
                found = true;
            }
        }
        if (!found) System.out.println("No low-stock products.");
    }

    public void generateInventoryValueReport() {
        double total = 0;
        for (Product product : products) {
            total += product.getPrice() * product.getStockQuantity();
        }
        System.out.printf("Total Inventory Value: %.2f%n", total);
    }
}
