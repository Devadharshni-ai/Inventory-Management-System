public class Product {
    private final String productID;
    private String name;
    private String category;
    private double price;
    private int stockQuantity;
    private int reorderLevel;

    public Product(String productID, String name, String category,
                   double price, int stockQuantity, int reorderLevel) {
        this.productID = productID;
        this.name = name;
        this.category = category;
        this.price = price;
        this.stockQuantity = stockQuantity;
        this.reorderLevel = reorderLevel;
    }

    public String getProductID() { return productID; }
    public String getName() { return name; }
    public String getCategory() { return category; }
    public double getPrice() { return price; }
    public int getStockQuantity() { return stockQuantity; }
    public int getReorderLevel() { return reorderLevel; }

    public void updateStock(int quantityChange) {
        stockQuantity += quantityChange;
    }

    public void displayProductDetails() {
        System.out.printf("ID: %s | Name: %s | Category: %s | Price: %.2f | Stock: %d | Reorder Level: %d%n",
                productID, name, category, price, stockQuantity, reorderLevel);
    }
}
