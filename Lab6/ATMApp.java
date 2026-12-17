package Lab6;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Scanner;



public class ATMApp {

    static class Account {
        private BigDecimal balance;

        public Account(BigDecimal initial) {
            if (initial == null || initial.compareTo(BigDecimal.ZERO) < 0) {
                throw new IllegalArgumentException("Initial balance cannot be negative or null");
            }
            this.balance = initial.setScale(2, RoundingMode.HALF_UP);
        }

        public BigDecimal getBalance() {
            return balance;
        }

        public void deposit(BigDecimal amount) {
            if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
                throw new IllegalArgumentException("Deposit amount must be positive.");
            }
            balance = balance.add(amount).setScale(2, RoundingMode.HALF_UP);
        }

        public void withdraw(BigDecimal amount) {
            if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
                throw new IllegalArgumentException("Withdrawal amount must be positive.");
            }
            if (amount.compareTo(balance) > 0) {
                throw new ArithmeticException("Insufficient funds.");
            }
            balance = balance.subtract(amount).setScale(2, RoundingMode.HALF_UP);
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Account account = new Account(new BigDecimal("1000.00")); // Initial balance
        boolean running = true;

        System.out.println("Welcome to the Console ATM!");

        while (running) {
            printMenu();
            System.out.print("Select an option (1-4): ");
            String choiceStr = scanner.nextLine().trim();

            try {
                int choice = Integer.parseInt(choiceStr); // may throw NumberFormatException

                switch (choice) {
                    case 1: // Check Balance
                        System.out.println("Current Balance: Rs." + account.getBalance());
                        break;

                    case 2: // Deposit
                        BigDecimal depositAmount = readAmount(scanner, "Enter amount to deposit: Rs.");
                        account.deposit(depositAmount); // may throw IllegalArgumentException
                        System.out.println("Deposited: Rs." + depositAmount + ". New Balance: Rs." + account.getBalance());
                        break;

                    case 3: // Withdraw
                        BigDecimal withdrawAmount = readAmount(scanner, "Enter amount to withdraw: Rs.");
                        account.withdraw(withdrawAmount); // may throw IllegalArgumentException or ArithmeticException
                        System.out.println("Please collect your cash. New Balance: Rs." + account.getBalance());
                        break;

                    case 4: // Exit
                        running = false;
                        System.out.println("Thank you for using the Console ATM. Goodbye!");
                        break;

                    default:
                        // Treat an invalid menu input as an IllegalArgumentException
                        throw new IllegalArgumentException("Invalid menu option. Please choose between 1 and 4.");
                }
            } catch (ArithmeticException ae) {
                // Handles insufficient funds and similar arithmetic constraints
                System.out.println("Transaction failed: " + ae.getMessage());
            } catch (IllegalArgumentException iae) {
                // Handles invalid menu options and invalid amounts, including format errors we wrap below
                System.out.println("Input error: " + iae.getMessage());
            } catch (Exception e) {
                // Any other unexpected runtime error
                System.out.println("Unexpected error: " + e.getClass().getSimpleName() + ": " + e.getMessage());
            } finally {
                // Finally block runs regardless of exceptions, keeping UX smooth
                if (running) {
                    System.out.println("\nReturning to main menu...\n");
                }
            }
        }
        scanner.close();
    }

    private static void printMenu() {
        System.out.println("------------------------------");
        System.out.println("1) Check Balance");
        System.out.println("2) Deposit");
        System.out.println("3) Withdraw");
        System.out.println("4) Exit");
        System.out.println("------------------------------");
    }

    private static BigDecimal readAmount(Scanner scanner, String prompt) {
        System.out.print(prompt);
        String input = scanner.nextLine().trim();
        try {
            BigDecimal value = new BigDecimal(input).setScale(2, RoundingMode.HALF_UP);
            return value;
        } catch (NumberFormatException nfe) {
            // Wrap as IllegalArgumentException to keep error handling consistent
            throw new IllegalArgumentException(
                    "Invalid amount format. Please enter a numeric value (e.g., 500 or 500.00).");
        }
    }
}
