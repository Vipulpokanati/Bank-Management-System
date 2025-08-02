import java.util.*;

abstract class BankAccount {
    protected String accountNumber;
    protected String customerName;
    protected double balance;

    public BankAccount(String accountNumber, String customerName) {
        this.accountNumber = accountNumber;
        this.customerName = customerName;
        this.balance = 0.0;
    }

    public abstract void deposit(double amount);

    public abstract void withdraw(double amount);

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getCustomerName() {
        return customerName;
    }

    public double getBalance() {
        return balance;
    }

    public void displayDetails() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Customer Name: " + customerName);
        System.out.println("Balance: ₹" + balance);
    }
}

class SavingsAccount extends BankAccount {

    public SavingsAccount(String accountNumber, String customerName) {
        super(accountNumber, customerName);
    }

    @Override
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("₹" + amount + " deposited successfully.");
        } else {
            System.out.println("Invalid amount.");
        }
    }

    @Override
    public void withdraw(double amount) {
        if (amount <= balance) {
            balance -= amount;
            System.out.println("₹" + amount + " withdrawn successfully.");
        } else {
            System.out.println("Insufficient balance.");
        }
    }
}

class CurrentAccount extends BankAccount {
    private static final double OVERDRAFT_LIMIT = 2000;

    public CurrentAccount(String accountNumber, String customerName) {
        super(accountNumber, customerName);
    }

    @Override
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("₹" + amount + " deposited successfully.");
        } else {
            System.out.println("Invalid amount.");
        }
    }

    @Override
    public void withdraw(double amount) {
        if (amount <= balance + OVERDRAFT_LIMIT) {
            balance -= amount;
            System.out.println("₹" + amount + " withdrawn successfully.");
        } else {
            System.out.println("Overdraft limit exceeded.");
        }
    }
}

class Bank {
    private Map<String, BankAccount> accounts = new HashMap<>();
    private Scanner scanner = new Scanner(System.in);

    public void createAccount() {
        System.out.print("Enter Account Number: ");
        String accNum = scanner.nextLine();
        if (accounts.containsKey(accNum)) {
            System.out.println("Account already exists.");
            return;
        }

        System.out.print("Enter Customer Name: ");
        String name = scanner.nextLine();

        System.out.print("Select Account Type (1. Savings  2. Current): ");
        int type = scanner.nextInt();
        scanner.nextLine(); // Consume newline

        BankAccount account;
        if (type == 1) {
            account = new SavingsAccount(accNum, name);
        } else if (type == 2) {
            account = new CurrentAccount(accNum, name);
        } else {
            System.out.println("Invalid account type.");
            return;
        }

        accounts.put(accNum, account);
        System.out.println("Account created successfully.");
    }

    public void deposit() {
        System.out.print("Enter Account Number: ");
        String accNum = scanner.nextLine();
        BankAccount account = accounts.get(accNum);
        if (account != null) {
            System.out.print("Enter Deposit Amount: ");
            double amount = scanner.nextDouble();
            scanner.nextLine();
            account.deposit(amount);
        } else {
            System.out.println("Account not found.");
        }
    }

    public void withdraw() {
        System.out.print("Enter Account Number: ");
        String accNum = scanner.nextLine();
        BankAccount account = accounts.get(accNum);
        if (account != null) {
            System.out.print("Enter Withdrawal Amount: ");
            double amount = scanner.nextDouble();
            scanner.nextLine();
            account.withdraw(amount);
        } else {
            System.out.println("Account not found.");
        }
    }

    public void viewAccount() {
        System.out.print("Enter Account Number: ");
        String accNum = scanner.nextLine();
        BankAccount account = accounts.get(accNum);
        if (account != null) {
            account.displayDetails();
        } else {
            System.out.println("Account not found.");
        }
    }

    public void deleteAccount() {
        System.out.print("Enter Account Number: ");
        String accNum = scanner.nextLine();
        if (accounts.containsKey(accNum)) {
            accounts.remove(accNum);
            System.out.println("Account deleted successfully.");
        } else {
            System.out.println("Account not found.");
        }
    }

    public void start() {
        while (true) {
            System.out.println("\n--- Core Banking System ---");
            System.out.println("1. Create Account");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. View Account");
            System.out.println("5. Delete Account");
            System.out.println("6. Exit");
            System.out.print("Choose an option: ");

            int choice = -1;
            try {
                choice = scanner.nextInt();
                scanner.nextLine(); // consume newline
            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Please enter a number.");
                scanner.nextLine(); // clear buffer
                continue;
            }

            switch (choice) {
                case 1:
                    createAccount();
                    break;
                case 2:
                    deposit();
                    break;
                case 3:
                    withdraw();
                    break;
                case 4:
                    viewAccount();
                    break;
                case 5:
                    deleteAccount();
                    break;
                case 6:
                    System.out.println("Thank you for using the Core Banking System.");
                    return;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }
}

public class BankingApp {
    public static void main(String[] args) {
        Bank bank = new Bank();
        bank.start();
    }
}
