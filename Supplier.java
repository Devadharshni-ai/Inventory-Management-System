public class Supplier {
    private final String supplierID;
    private final String name;
    private final String contactNumber;

    public Supplier(String supplierID, String name, String contactNumber) {
        this.supplierID = supplierID;
        this.name = name;
        this.contactNumber = contactNumber;
    }

    public String getSupplierID() { return supplierID; }
    public String getName() { return name; }

    public void displaySupplierDetails() {
        System.out.printf("ID: %s | Name: %s | Contact: %s%n",
                supplierID, name, contactNumber);
    }
}
