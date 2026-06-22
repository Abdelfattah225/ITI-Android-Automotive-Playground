package app;

import bank.BankSystem;

public class BankApp {
    public static void main(String[] args) {
        BankSystem bank = new BankSystem();
        bank.showMenu();
    }
}