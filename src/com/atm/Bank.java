package com.atm;

import java.io.*;
import java.util.*;

public class Bank {
    private Map<String, Account> accounts = new HashMap<>();
    private String dataFile;

    public Bank(String dataFile) {
        this.dataFile = dataFile;
        // ensure directory exists
        File f = new File(dataFile);
        if (f.getParentFile() != null) f.getParentFile().mkdirs();
    }

    public void addAccount(Account a) {
        accounts.put(a.getUsername(), a);
    }

    public Account authenticate(String username, String pin) {
        Account a = accounts.get(username);
        if (a != null && a.getPin().equals(pin)) return a;
        return null;
    }

    public void listUsers() {
        System.out.println("Users:");
        for (String u: accounts.keySet()) {
            System.out.println("- " + u);
        }
    }

    public void loadAccounts() {
        File f = new File(dataFile);
        if (!f.exists()) {
            // create default users
            Account admin = new Account("admin","0000",0.0);
            Account u1 = new Account("user1","1234",1000.0);
            u1.addTransaction("DEPOSIT:1000.0");
            addAccount(admin);
            addAccount(u1);
            saveAccounts();
            return;
        }
        try (BufferedReader br = new BufferedReader(new FileReader(f))) {
            String line;
            while ((line = br.readLine()) != null) {
                Account a = Account.deserialize(line);
                if (a != null) accounts.put(a.getUsername(), a);
            }
        } catch (Exception e) {
            System.out.println("Error loading accounts: " + e.getMessage());
        }
    }

    public void saveAccounts() {
        try (PrintWriter pw = new PrintWriter(new FileWriter(dataFile,false))) {
            for (Account a: accounts.values()) {
                pw.println(a.serialize());
            }
        } catch (Exception e) {
            System.out.println("Error saving accounts: " + e.getMessage());
        }
    }
}
