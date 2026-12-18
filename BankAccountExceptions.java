import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

// Custom exception for withdrawals when the account has insufficient funds.
class InsufficientFundsException extends Exception {
    public InsufficientFundsException(String message) {
        super(message);
    }
}

// Represents a simple bank account.
class BankAccount {
    private double balance;
    private final List<String> transactions;

    public BankAccount(double openingBalance) {
        if (openingBalance < 0) {
            throw new IllegalArgumentException("Opening balance cannot be negative.");
        }
        this.balance = openingBalance;
        this.transactions = new ArrayList<>();
        transactions.add(String.format("Account opened with: Rs. %.2f", openingBalance));
    }

    public void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Deposit amount must be greater than zero.");
            return;
        }

        balance += amount;
        transactions.add(String.format("Deposited: Rs. %.2f | Balance: Rs. %.2f",
                amount, balance));
        System.out.printf("Successfully deposited Rs. %.2f%n", amount);
    }

    public void withdraw(double amount) throws InsufficientFundsException {
        if (amount <= 0) {
            System.out.println("Withdrawal amount must be greater than zero.");
            return;
        }

        if (amount > balance) {
            throw new InsufficientFundsException(
                    String.format("Withdrawal denied. Available balance: Rs. %.2f", balance));
        }

        balance -= amount;
        transactions.add(String.format("Withdrawn: Rs. %.2f | Balance: Rs. %.2f",
                amount, balance));
        System.out.printf("Successfully withdrawn Rs. %.2f%n", amount);
    }

    public double getBalance() {
        return balance;
    }

    public void printTransactions() {
        System.out.println("\\n========== TRANSACTION HISTORY ==========");
        if (transactions.isEmpty()) {
            System.out.println("No transactions available.");
        } else {
            for (int i = 0; i < transactions.size(); i++) {
                System.out.printf("%2d. %s%n", i + 1, transactions.get(i));
            }
        }
        System.out.println("==========================================");
    }
}

// Driver class.
public class BankAccountWithExceptions {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        BankAccount account = new BankAccount(1000.00);

        System.out.println("===== BANK ACCOUNT MENU =====");

        boolean running = true;
        while (running) {
            System.out.println("\\n1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Check balance");
            System.out.println("4. Print transaction history");
            System.out.println("5. Exit");
            System.out.print("Choose an option: ");

            if (!scanner.hasNextInt()) {
                System.out.println("Please enter a valid menu number.");
                scanner.next();
                continue;
            }

            int choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter deposit amount: Rs. ");
                    if (scanner.hasNextDouble()) {
                        account.deposit(scanner.nextDouble());
                    } else {
                        System.out.println("Please enter a valid amount.");
                        scanner.next();
                    }
                    break;

                case 2:
                    System.out.print("Enter withdrawal amount: Rs. ");
                    if (scanner.hasNextDouble()) {
                        double amount = scanner.nextDouble();
                        try {
                            account.withdraw(amount);
                        } catch (InsufficientFundsException e) {
                            System.out.println("Transaction failed: " + e.getMessage());
                        }
                    } else {
                        System.out.println("Please enter a valid amount.");
                        scanner.next();
                    }
                    break;

                case 3:
                    System.out.printf("Current balance: Rs. %.2f%n", account.getBalance());
                    break;

                case 4:
                    account.printTransactions();
                    break;

                case 5:
                    running = false;
                    System.out.println("Thank you for using the bank account program.");
                    break;

                default:
                    System.out.println("Invalid option. Choose between 1 and 5.");
            }
        }

        scanner.close();
    }
}
