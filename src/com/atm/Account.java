package com.atm;

import java.util.ArrayList;
import java.util.List;

public class Account {
    private String username;
    private String pin;
    private double balance;
    private List<String> transactions = new ArrayList<>();

    public Account(String username, String pin, double balance) {
        this.username = username;
        this.pin = pin;
        this.balance = balance;
    }

    public String getUsername() { return username; }
    public String getPin() { return pin; }
    public void setPin(String pin) { this.pin = pin; }
    public double getBalance() { return balance; }

    public void deposit(double amt) {
        this.balance += amt;
        transactions.add("DEPOSIT:" + amt);
    }

    public boolean withdraw(double amt) {
        if (amt <= balance) {
            balance -= amt;
            transactions.add("WITHDRAW:" + amt);
            return true;
        }
        return false;
    }

    public void addTransaction(String t) {
        transactions.add(t);
    }

    public String serialize() {
        // username|pin|balance|tx1;tx2;tx3
        StringBuilder sb = new StringBuilder();
        sb.append(username).append('|').append(pin).append('|').append(balance).append('|');
        for (int i=0;i<transactions.size();i++) {
            sb.append(transactions.get(i));
            if (i < transactions.size()-1) sb.append(';');
        }
        return sb.toString();
    }

    public static Account deserialize(String line) {
        String[] parts = line.split("\\|", -1);
        if (parts.length < 4) return null;
        Account a = new Account(parts[0], parts[1], Double.parseDouble(parts[2]));
        String tx = parts[3];
        if (!tx.isEmpty()) {
            String[] tks = tx.split(";");
            for (String t: tks) a.addTransaction(t);
        }
        return a;
    }

    public void printMiniStatement() {
        int start = Math.max(0, transactions.size() - 5);
        for (int i = start; i < transactions.size(); i++) {
            System.out.println(transactions.get(i));
        }
        if (transactions.isEmpty()) System.out.println("No transactions yet.");
    }
}

