import java.util.*;
import java.text.SimpleDateFormat;

class Transaction {
    String type;       // Deposit or Withdraw
    double amount;
    String date;

    Transaction(String type, double amount) {
        this.type = type;
        this.amount = amount;
        this.date = new SimpleDateFormat("dd-MM-yyyy HH:mm:ss").format(new Date());
    }

    @Override
    public String toString() {
        return date + " | " + type + " | ₹" + amount;
    }
}

class BankAccount {
    private String accountNumber;
    private String name;
    private String accountType;
    private double balance;
    private final double DAILY_LIMIT = 10000.0;
    private double withdrawnToday = 0.0;
    private List<Transaction> transactions = new ArrayList<>();

    // --- Create Account ---
    public void createAccount(Scanner sc) {
        System.out.print("\nEnter Name: ");
        name = sc.nextLine();
        System.out.print("Enter Account Number: ");
        accountNumber = sc.nextLine();
        System.out.print("Enter Account Type (Savings/Current): ");
        accountType = sc.nextLine();
        System.out.print("Enter Initial Deposit: ₹");
        balance = sc.nextDouble();
        sc.nextLine(); // consume newline
        System.out.println("\n✅ Account Created Successfully!\n");
    }

    // --- Deposit Money ---
    public void deposit(Scanner sc) {
        System.out.print("Enter amount to deposit: ₹");
        double amount = sc.nextDouble();
        if (amount <= 0) {
            System.out.println("❌ Invalid deposit amount!");
            return;
        }
        balance += amount;
        transactions.add(new Transaction("Deposit", amount));
        System.out.println("✅ Deposit successful. New Balance: ₹" + balance);
    }

    // --- Withdraw Money ---
    public void withdraw(Scanner sc) {
        System.out.print("Enter amount to withdraw: ₹");
        double amount = sc.nextDouble();

        if (amount <= 0) {
            System.out.println("❌ Invalid withdrawal amount!");
            return;
        }
        if (amount > balance) {
            System.out.println("❌ Insufficient balance!");
            return;
        }
        if (withdrawnToday + amount > DAILY_LIMIT) {
            System.out.println("⚠️ Daily withdrawal limit of ₹" + DAILY_LIMIT + " exceeded!");
            return;
        }

        balance -= amount;
        withdrawnToday += amount;
        transactions.add(new Transaction("Withdraw", amount));
        System.out.println("✅ Withdrawal successful. Remaining Balance: ₹" + balance);
    }

    // --- Check Balance ---
    public void checkBalance() {
        System.out.println("\n💰 Current Balance: ₹" + balance);
    }

    // --- Display Account Info ---
    public void displayInfo() {
        System.out.println("\n--- 🧾 Account Information ---");
        System.out.println("Name: " + name);
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Account Type: " + accountType);
        System.out.println("Balance: ₹" + balance);
    }

    // --- Print Passbook ---
    public void printPassbook() {
        System.out.println("\n📘 --- Mini Statement ---");
        if (transactions.isEmpty()) {
            System.out.println("No transactions found!");
        } else {
            for (Transaction t : transactions) {
                System.out.println(t);
            }
        }
    }
}

public class BankingSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        BankAccount account = new BankAccount();
        int choice;

        do {
            System.out.println("\n=== 🏦 Banking System Menu ===");
            System.out.println("1. Create Account");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Check Balance");
            System.out.println("5. Display Account Info");
            System.out.println("6. Print Passbook");
            System.out.println("7. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1 -> account.createAccount(sc);
                case 2 -> account.deposit(sc);
                case 3 -> account.withdraw(sc);
                case 4 -> account.checkBalance();
                case 5 -> account.displayInfo();
                case 6 -> account.printPassbook();
                case 7 -> System.out.println("👋 Thank you for using the Banking System!");
                default -> System.out.println("❌ Invalid choice! Please try again.");
            }
        } while (choice != 7);

        sc.close();
    }
}