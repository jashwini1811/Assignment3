import java.util.Scanner;

class BankAccount {
    private String accountNumber;
    private String accountHolderName;
    private double balance;
    private String accountType;

    
    public BankAccount(String accountNumber, String accountHolderName, double balance, String accountType) {
        this.accountNumber = accountNumber;
        this.accountHolderName = accountHolderName;
        this.balance = (balance >= 1000) ? balance : 1000;

        if (accountType.equalsIgnoreCase("Savings") || accountType.equalsIgnoreCase("Current")) {
            this.accountType = accountType;
        } else {
            this.accountType = "Savings";
        }
    }

    
    public String getAccountNumber() {
        return accountNumber;
    }

    public String getAccountHolderName() {
        return accountHolderName;
    }

    public double getBalance() {
        return balance;
    }

    public String getAccountType() {
        return accountType;
    }

    
    public void setAccountHolderName(String name) {
        if (name != null && !name.trim().isEmpty()) {
            this.accountHolderName = name;
        } else {
            System.out.println("Invalid name!");
        }
    }

    public void setAccountType(String type) {
        if (type.equalsIgnoreCase("Savings") || type.equalsIgnoreCase("Current")) {
            this.accountType = type;
        } else {
            System.out.println("Invalid account type!");
        }
    }

    
    public boolean deposit(double amount) {
        if (amount > 0 && amount < 50000) {
            balance += amount;
            return true;
        }
        return false;
    }

    
    public boolean withdraw(double amount) {
        if (amount > 0 && balance - amount >= 1000) {
            balance -= amount;
            return true;
        }
        return false;
    }

    
    public void displayAccountInfo() {
        System.out.println("\n--- Account Details ---");
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Holder Name: " + accountHolderName);
        System.out.println("Balance: ₹" + balance);
        System.out.println("Account Type: " + accountType);
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Account Number:");
        String accNo = sc.nextLine();

        System.out.println("Enter Account Holder Name:");
        String holderName = sc.nextLine();

        System.out.println("Enter Initial Balance:");
        double balance = sc.nextDouble();
        sc.nextLine();

        System.out.println("Enter Account Type (Savings/Current):");
        String accType = sc.nextLine();

        BankAccount acc = new BankAccount(accNo, holderName, balance, accType);

        acc.displayAccountInfo();

        System.out.println("\nEnter deposit amount:");
        double depositAmount = sc.nextDouble();
        if (acc.deposit(depositAmount)) {
            System.out.println("Deposit successful! New Balance: ₹" + acc.getBalance());
        } else {
            System.out.println("Deposit failed!");
        }

        System.out.println("\nEnter withdrawal amount:");
        double withdrawAmount = sc.nextDouble();
        if (acc.withdraw(withdrawAmount)) {
            System.out.println("Withdrawal successful! New Balance: ₹" + acc.getBalance());
        } else {
            System.out.println("Insufficient balance! Minimum ₹1000 must be maintained.");
        }

        acc.displayAccountInfo();

        sc.close();
    }
}
