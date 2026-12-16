# Inventory Management System (Java)

A console-based Java mini project based on the uploaded *Inventory Management System* report.

## Features
- Add products and suppliers
- Record purchases (increases stock)
- Record sales (checks available stock and decreases stock)
- View all products, suppliers, and transaction history
- Generate low-stock and inventory-value reports

## Requirements
- JDK 17 or later
- Command Prompt, PowerShell, Terminal, or an IDE such as IntelliJ IDEA / Eclipse / VS Code

## Run from the project folder

### Windows
```bash
javac -d out src/*.java
java -cp out Main
```

### macOS / Linux
```bash
javac -d out src/*.java
java -cp out Main
```

## Project structure
```text
InventoryManagementSystem/
├── src/
│   ├── Main.java
│   ├── Product.java
│   ├── Supplier.java
│   ├── StockEntry.java
│   ├── Transaction.java
│   └── InventoryManager.java
├── .gitignore
└── README.md
```

## Important note about data
This version keeps products, suppliers, and transactions in Java `ArrayList` collections while the program is running. Data is cleared when the application exits. It does not currently use MySQL or permanent file/database storage.

## GitHub
Create a new GitHub repository, then run these commands from this folder:
```bash
git init
git add .
git commit -m "Add Java Inventory Management System"
git branch -M main
git remote add origin https://github.com/YOUR-USERNAME/YOUR-REPOSITORY.git
git push -u origin main
```
Replace the remote URL with your own GitHub repository URL.
