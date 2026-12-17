import java.util.*;
import java.text.SimpleDateFormat;

class Transaction {
    String type; // "Purchase" or "Shipping"
    String productName;
    int quantity;
    double amount;
    String date;

    Transaction(String type, String productName, int quantity, double amount) {
        this.type = type;
        this.productName = productName;
        this.quantity = quantity;
        this.amount = amount;
        this.date = new SimpleDateFormat("dd-MM-yyyy").format(new Date());
    }

    @Override
    public String toString() {
        return date + " | " + type + " | " + productName + " | Qty: " + quantity + " | ₹" + amount;
    }
}

class Product {
    private String id;
    private String name;
    private double costPrice;
    private double sellingPrice;
    private int stock;

    public Product(String id, String name, double costPrice, double sellingPrice, int stock) {
        this.id = id;
        this.name = name;
        this.costPrice = costPrice;
        this.sellingPrice = sellingPrice;
        this.stock = stock;
    }

    public String getName() { return name; }
    public double getCostPrice() { return costPrice; }
    public double getSellingPrice() { return sellingPrice; }
    public int getStock() { return stock; }

    public void purchase(int qty) {
        stock += qty;
    }

    public boolean ship(int qty) {
        if (qty > stock) return false;
        stock -= qty;
        return true;
    }

    public double getProfitOrLoss() {
        return (sellingPrice - costPrice) * stock;
    }

    public void displayInfo() {
        System.out.println("\n--- Product Info ---");
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Cost Price: ₹" + costPrice);
        System.out.println("Selling Price: ₹" + sellingPrice);
        System.out.println("Available Stock: " + stock);
    }

    @Override
    public String toString() {
        return id + " | " + name + " | ₹" + sellingPrice + " | Stock: " + stock;
    }
}

public class InventoryManagement {
    static Scanner sc = new Scanner(System.in);
    static List<Product> products = new ArrayList<>();
    static List<Transaction> transactions = new ArrayList<>();

    public static void main(String[] args) {
        int choice;
        do {
            System.out.println("\n=== 🏷 Inventory Management System ===");
            System.out.println("1. Add Product");
            System.out.println("2. List All Products");
            System.out.println("3. Display Product Info");
            System.out.println("4. Purchase Stock");
            System.out.println("5. Ship Product");
            System.out.println("6. Show Balance Stock");
            System.out.println("7. Calculate Profit/Loss");
            System.out.println("8. Purchase Report");
            System.out.println("9. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1 -> addProduct();
                case 2 -> listProducts();
                case 3 -> showProductInfo();
                case 4 -> purchaseProduct();
                case 5 -> shipProduct();
                case 6 -> showStock();
                case 7 -> showProfitLoss();
                case 8 -> purchaseReport();
                case 9 -> System.out.println("✅ Exiting... Thank you!");
                default -> System.out.println("❌ Invalid choice! Try again.");
            }
        } while (choice != 9);
    }

    static void addProduct() {
        System.out.print("Enter Product ID: ");
        String id = sc.nextLine();
        System.out.print("Enter Product Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Cost Price: ₹");
        double cp = sc.nextDouble();
        System.out.print("Enter Selling Price: ₹");
        double sp = sc.nextDouble();
        System.out.print("Enter Initial Stock: ");
        int stock = sc.nextInt();
        sc.nextLine();

        products.add(new Product(id, name, cp, sp, stock));
        System.out.println("✅ Product added successfully!");
    }

    static void listProducts() {
        if (products.isEmpty()) {
            System.out.println("No products found!");
            return;
        }
        System.out.println("\n--- Product List ---");
        for (Product p : products) {
            System.out.println(p);
        }
    }

    static void showProductInfo() {
        System.out.print("Enter Product Name: ");
        String name = sc.nextLine();
        for (Product p : products) {
            if (p.getName().equalsIgnoreCase(name)) {
                p.displayInfo();
                return;
            }
        }
        System.out.println("❌ Product not found!");
    }

    static void purchaseProduct() {
        System.out.print("Enter Product Name: ");
        String name = sc.nextLine();
        for (Product p : products) {
            if (p.getName().equalsIgnoreCase(name)) {
                System.out.print("Enter Quantity to Purchase: ");
                int qty = sc.nextInt();
                double amount = qty * p.getCostPrice();
                p.purchase(qty);
                transactions.add(new Transaction("Purchase", name, qty, amount));
                System.out.println("✅ Purchase Recorded Successfully!");
                return;
            }
        }
        System.out.println("❌ Product not found!");
    }

    static void shipProduct() {
        System.out.print("Enter Product Name: ");
        String name = sc.nextLine();
        for (Product p : products) {
            if (p.getName().equalsIgnoreCase(name)) {
                System.out.print("Enter Quantity to Ship: ");
                int qty = sc.nextInt();
                if (p.ship(qty)) {
                    double amount = qty * p.getSellingPrice();
                    transactions.add(new Transaction("Shipping", name, qty, amount));
                    System.out.println("✅ Shipping Successful!");
                } else {
                    System.out.println("❌ Insufficient stock!");
                }
                return;
            }
        }
        System.out.println("❌ Product not found!");
    }

    static void showStock() {
        System.out.println("\n--- Stock Balance ---");
        for (Product p : products) {
            System.out.println(p.getName() + " -> Stock: " + p.getStock());
        }
    }

    static void showProfitLoss() {
        double total = 0;
        for (Product p : products) {
            total += p.getProfitOrLoss();
        }
        System.out.println("\n📊 Total Profit/Loss (based on current stock): ₹" + total);
    }

    static void purchaseReport() {
        if (transactions.isEmpty()) {
            System.out.println("No transactions found!");
            return;
        }
        System.out.println("\n--- 🧾 Purchase Report ---");
        for (Transaction t : transactions) {
            if (t.type.equals("Purchase"))
                System.out.println(t);
        }
    }
}
