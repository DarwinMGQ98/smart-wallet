package com.wallet;

public class SmartWallet {
    private double balance;
    private String userType; 
    private boolean active;

    public SmartWallet(String userType) {
        this.balance = 0.0;
        this.userType = userType;
        this.active = true;
    }

    public boolean deposit(double amount) {
        if (amount <= 0) return false;
        
        double potentialNewBalance = balance + amount;
        
        if (amount > 100) {
            potentialNewBalance += (amount * 0.01);
        }

        if (userType.equals("Standard") && potentialNewBalance > 5000) {
            return false;
        }

        this.balance = potentialNewBalance;
        return true;
    }

    public boolean withdraw(double amount) {
        if (amount <= 0 || amount > balance) return false;

        this.balance -= amount;

        if (this.balance == 0) {
            this.active = false;
        }
        return true;
    }

    public double getBalance() { return balance; }
    public boolean isActive() { return active; }
}