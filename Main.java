import java.util.Scanner;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        InventoryManager manager = new InventoryManager();
        boolean running = true;

        while (running) {
            showMenu();
            int choice = readInt("Enter choice: ");

            switch (choice) {
                case 1 -> addProduct(manager);
                case 2 -> addSupplier(manager);
                case 3 -> recordPurchase(manager);
                case 4 -> recordSale(manager);
                case 5 -> manager.generateLowStockReport();
                case 6 -> manager.generateInventoryValueReport();
                case 7 -> manager.listAllProducts();
                case 8 -> manager.listAllSuppliers();
                case 9 -> manager.listTransactions();
                case 10 -> {
                    System.out.println("Exiting system...");
                    running = false;
                }
                default -> System.out.println("Invalid choice. Please select 1-10.");
            }
        }
        scanner.close();
    }

    private static void showMenu() {
        System.out.println("\\n====== INVENTORY MANAGEMENT SYSTEM ======");
        System.out.println("1. Add Product");
        System.out.println("2. Add Supplier");
        System.out.println("3. Record Purchase");
        System.out.println("4. Record Sale");
        System.out.println("5. Low Stock Report");
        System.out.println("6. Inventory Value Report");
        System.out.println("7. List All Products");
        System.out.println("8. List All Suppliers");
        System.out.println("9. Transaction History");
        System.out.println("10. Exit");
    }

    private static void addProduct(InventoryManager manager) {
        System.out.print("Enter Product ID: ");
        String id = scanner.nextLine().trim();
        System.out.print("Enter Name: ");
        String name = scanner.nextLine().trim();
        System.out.print("Enter Category: ");
        String category = scanner.nextLine().trim();
        double price = readDouble("Enter Price: ");
        int quantity = readInt("Enter Stock Quantity: ");
        int reorder = readInt("Enter Reorder Level: ");

        if (id.isEmpty() || name.isEmpty() || category.isEmpty()
                || price < 0 || quantity < 0 || reorder < 0) {
            System.out.println("Invalid product details. Values cannot be empty or negative.");
            return;
        }

        Product product = new Product(id, name, category, price, quantity, reorder);
        if (manager.addProduct(product)) System.out.println("Product added successfully!");
        else System.out.println("A product with this ID already exists.");
    }

    private static void addSupplier(InventoryManager manager) {
        System.out.print("Enter Supplier ID: ");
        String id = scanner.nextLine().trim();
        System.out.print("Enter Supplier Name: ");
        String name = scanner.nextLine().trim();
        System.out.print("Enter Contact Number: ");
        String contact = scanner.nextLine().trim();

        if (id.isEmpty() || name.isEmpty() || contact.isEmpty()) {
            System.out.println("Supplier details cannot be empty.");
            return;
        }
        if (manager.addSupplier(new Supplier(id, name, contact)))
            System.out.println("Supplier added successfully!");
        else System.out.println("A supplier with this ID already exists.");
    }

    private static void recordPurchase(InventoryManager manager) {
        System.out.print("Enter Product ID for Purchase: ");
        Product product = manager.getProductById(scanner.nextLine().trim());
        if (product == null) {
            System.out.println("Product not found!");
            return;
        }
        System.out.print("Enter Supplier ID: ");
        Supplier supplier = manager.getSupplierById(scanner.nextLine().trim());
        if (supplier == null) {
            System.out.println("Supplier not found!");
            return;
        }
        int quantity = readInt("Enter Quantity: ");
        manager.recordPurchase(product, quantity, supplier);
    }

    private static void recordSale(InventoryManager manager) {
        System.out.print("Enter Product ID for Sale: ");
        Product product = manager.getProductById(scanner.nextLine().trim());
        if (product == null) {
            System.out.println("Product not found!");
            return;
        }
        int quantity = readInt("Enter Quantity: ");
        manager.recordSale(product, quantity);
    }

    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                int value = Integer.parseInt(scanner.nextLine().trim());
                return value;
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid whole number.");
            }
        }
    }

    private static double readDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                double value = Double.parseDouble(scanner.nextLine().trim());
                return value;
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }
}
