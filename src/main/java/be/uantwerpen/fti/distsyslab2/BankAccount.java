package be.uantwerpen.fti.distsyslab2;

public class BankAccount {
    private double balance;

    public BankAccount(double initialBalance) {
        this.balance = initialBalance;
    }

    public synchronized double getBalance() { return this.balance; }
    public synchronized void deposit(double amount) { this.balance += amount; }
    public synchronized void withdraw(double amount) {
        if (amount <= this.balance) {
            this.balance -= amount;
        } else {
            throw new IllegalStateException("Insufficient balance");
        }
    }
}
