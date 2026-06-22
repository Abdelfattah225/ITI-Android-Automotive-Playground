package bank;

public interface IBankOperations {
    void deposit(double amount);
    boolean withdraw(double amount);
    double getBalance();
    boolean transferTo(BankAccount target, double amount);
    void receiveFrom(BankAccount source, double amount);
}