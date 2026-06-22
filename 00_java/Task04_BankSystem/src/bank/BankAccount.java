package bank;

public class BankAccount implements IBankOperations {
    private static int idCounter = 1000;
    
    private int accountId;
    private String ownerName;
    private double balance;

    public BankAccount(String ownerName) {
        this.accountId = ++idCounter;
        this.ownerName = ownerName;
        this.balance = 0.0;
    }

    public int getAccountId() {
        return accountId;
    }

    public String getOwnerName() {
        return ownerName;
    }

    @Override
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposited: $" + amount);
        } else {
            System.out.println("Invalid amount!");
        }
    }

    @Override
    public boolean withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("Withdrawn: $" + amount);
            return true;
        }
        System.out.println("Insufficient balance or invalid amount!");
        return false;
    }

    @Override
    public double getBalance() {
        return balance;
    }

    @Override
    public boolean transferTo(BankAccount target, double amount) {
        if (target == null || target.getAccountId() == this.accountId) {
            System.out.println("Invalid transfer target!");
            return false;
        }
        if (withdraw(amount)) {
            target.receiveFrom(this, amount);
            System.out.println("Transferred $" + amount + " to Account #" + target.getAccountId());
            return true;
        }
        return false;
    }

    @Override
    public void receiveFrom(BankAccount source, double amount) {
        balance += amount;
    }

    @Override
    public String toString() {
        return "Account #" + accountId + " | Owner: " + ownerName + " | Balance: $" + balance;
    }
}