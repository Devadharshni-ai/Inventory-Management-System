import java.time.LocalDate;

public class StockEntry {
    private final String entryID;
    private final Product product;
    private final int quantityAdded;
    private final LocalDate date;
    private final Supplier supplier;

    public StockEntry(String entryID, Product product, int quantityAdded,
                      LocalDate date, Supplier supplier) {
        this.entryID = entryID;
        this.product = product;
        this.quantityAdded = quantityAdded;
        this.date = date;
        this.supplier = supplier;
    }

    public void recordEntry() {
        product.updateStock(quantityAdded);
    }

    public String getEntryID() { return entryID; }
    public LocalDate getDate() { return date; }
    public Supplier getSupplier() { return supplier; }
}
