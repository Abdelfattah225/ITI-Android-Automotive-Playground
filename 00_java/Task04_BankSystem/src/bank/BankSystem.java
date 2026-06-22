package bank;

import java.util.ArrayList;
import java.util.Scanner;

public class BankSystem {
    private ArrayList<BankAccount> accounts = new ArrayList<>();
    private Scanner sc = new Scanner(System.in);

    public void createAccount() {
        System.out.print("Enter owner name: ");
        String name = sc.nextLine();
        BankAccount acc = new BankAccount(name);
        accounts.add(acc);
        System.out.println("Account created! " + acc);
    }

    public void removeAccount() {
        BankAccount acc = findAccount();
        if (acc != null) {
            accounts.remove(acc);
            System.out.println("Account removed: #" + acc.getAccountId());
        }
    }

    public void deposit() {
        BankAccount acc = findAccount();
        if (acc != null) {
            System.out.print("Enter amount: ");
            double amount = sc.nextDouble();
            sc.nextLine(); // consume newline
            acc.deposit(amount);
        }
    }

    public void withdraw() {
        BankAccount acc = findAccount();
        if (acc != null) {
            System.out.print("Enter amount: ");
            double amount = sc.nextDouble();
            sc.nextLine();
            acc.withdraw(amount);
        }
    }

    public void checkBalance() {
        BankAccount acc = findAccount();
        if (acc != null) {
            System.out.println("Current balance: $" + acc.getBalance());
        }
    }

    public void transfer() {
        System.out.println("--- Source Account ---");
        BankAccount source = findAccount();
        if (source == null) return;

        System.out.println("--- Target Account ---");
        BankAccount target = findAccount();
        if (target == null) return;

        System.out.print("Enter amount to transfer: ");
        double amount = sc.nextDouble();
        sc.nextLine();

        source.transferTo(target, amount);
    }

    private BankAccount findAccount() {
        System.out.print("Enter account ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        for (BankAccount acc : accounts) {
            if (acc.getAccountId() == id) {
                return acc;
            }
        }
        System.out.println("Account not found!");
        return null;
    }

    public void listAccounts() {
        if (accounts.isEmpty()) {
            System.out.println("No accounts found.");
            return;
        }
        for (BankAccount acc : accounts) {
            System.out.println(acc);
        }
    }

    public void showMenu() {
        while (true) {
            System.out.println("\n===== BANK SYSTEM =====");
            System.out.println("1. Create Account");
            System.out.println("2. Remove Account");
            System.out.println("3. Deposit");
            System.out.println("4. Withdraw");
            System.out.println("5. Check Balance");
            System.out.println("6. Transfer");
            System.out.println("7. List All Accounts");
            System.out.println("0. Exit");
            System.out.print("Choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1: createAccount(); break;
                case 2: removeAccount(); break;
                case 3: deposit(); break;
                case 4: withdraw(); break;
                case 5: checkBalance(); break;
                case 6: transfer(); break;
                case 7: listAccounts(); break;
                case 0: 
                    System.out.println("Goodbye!"); 
                    return;
                default: 
                    System.out.println("Invalid choice!");
            }
        }
    }
}