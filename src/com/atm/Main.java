package com.atm;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Bank bank = new Bank("data/accounts.txt");
        bank.loadAccounts();
        Scanner sc = new Scanner(System.in);

        System.out.println("=== ATM Simulation ===");
        while (true) {
            System.out.println("\nSelect:");
            System.out.println("1) Login");
            System.out.println("2) Admin Login");
            System.out.println("3) Exit");
            System.out.print("Choice: ");
            String c = sc.nextLine().trim();
            if (c.equals("1")) {
                System.out.print("Username: ");
                String user = sc.nextLine().trim();
                System.out.print("PIN: ");
                String pin = sc.nextLine().trim();
                Account acc = bank.authenticate(user, pin);
                if (acc == null) {
                    System.out.println("Invalid credentials.");
                } else {
                    userMenu(sc, bank, acc);
                }
            } else if (c.equals("2")) {
                System.out.print("Admin username: ");
                String user = sc.nextLine().trim();
                System.out.print("PIN: ");
                String pin = sc.nextLine().trim();
                if ("admin".equals(user) && "0000".equals(pin)) {
                    adminMenu(sc, bank);
                } else {
                    System.out.println("Invalid admin credentials.");
                }
            } else if (c.equals("3")) {
                bank.saveAccounts();
                System.out.println("Goodbye!");
                break;
            } else {
                System.out.println("Invalid choice.");
            }
        }
        sc.close();
    }

    private static void userMenu(Scanner sc, Bank bank, Account acc) {
        while (true) {
            System.out.println("\nUser: " + acc.getUsername());
            System.out.println("1) Balance");
            System.out.println("2) Deposit");
            System.out.println("3) Withdraw");
            System.out.println("4) Mini-statement");
            System.out.println("5) Change PIN");
            System.out.println("6) Logout");
            System.out.print("Choice: ");
            String ch = sc.nextLine().trim();
            if (ch.equals("1")) {
                System.out.println("Balance: " + acc.getBalance());
            } else if (ch.equals("2")) {
                System.out.print("Amount to deposit: ");
                double amt = Double.parseDouble(sc.nextLine().trim());
                acc.deposit(amt);
                System.out.println("Deposited. New balance: " + acc.getBalance());
                bank.saveAccounts();
            } else if (ch.equals("3")) {
                System.out.print("Amount to withdraw: ");
                double amt = Double.parseDouble(sc.nextLine().trim());
                if (acc.withdraw(amt)) {
                    System.out.println("Withdrawn. New balance: " + acc.getBalance());
                    bank.saveAccounts();
                } else {
                    System.out.println("Insufficient funds.");
                }
            } else if (ch.equals("4")) {
                System.out.println("Mini-statement:");
                acc.printMiniStatement();
            } else if (ch.equals("5")) {
                System.out.print("Enter new PIN: ");
                String newPin = sc.nextLine().trim();
                acc.setPin(newPin);
                bank.saveAccounts();
                System.out.println("PIN changed.");
            } else if (ch.equals("6")) {
                break;
            } else {
                System.out.println("Invalid choice.");
            }
        }
    }

    private static void adminMenu(Scanner sc, Bank bank) {
        while (true) {
            System.out.println("\nAdmin Menu:");
            System.out.println("1) Create user");
            System.out.println("2) List users");
            System.out.println("3) Back");
            System.out.print("Choice: ");
            String ch = sc.nextLine().trim();
            if (ch.equals("1")) {
                System.out.print("Username: ");
                String uname = sc.nextLine().trim();
                System.out.print("PIN: ");
                String pin = sc.nextLine().trim();
                System.out.print("Initial balance: ");
                double bal = Double.parseDouble(sc.nextLine().trim());
                Account a = new Account(uname, pin, bal);
                bank.addAccount(a);
                bank.saveAccounts();
                System.out.println("User created.");
            } else if (ch.equals("2")) {
                bank.listUsers();
            } else if (ch.equals("3")) {
                break;
            } else {
                System.out.println("Invalid choice.");
            }
        }
    }
}
