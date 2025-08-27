package org.example;

/**
 * Represents a bank account with a balance that supports controlled deposits
 * and withdrawals, preventing negative balances.
 */
public class BankAccount {

    /**
     * The current balance of the bank account.
     */
    private double balance;

    /**
     * Constructs a new bank account with a zero balance.
     */
    public BankAccount() {
        this.balance = 0.0;
    }

    /**
     * Constructs a new bank account with the given initial balance.
     *
     * @param initialBalance the initial balance; must not be negative
     * @throws IllegalArgumentException if initialBalance is negative
     */
    public BankAccount(final double initialBalance) {
        if (initialBalance < 0) {
            throw new IllegalArgumentException("Initial balance cannot be negative.");
        }
        this.balance = initialBalance;
    }

    /**
     * Deposits the specified amount into the bank account.
     *
     * @param amount the amount to deposit; must be positive
     * @throws IllegalArgumentException if amount is not positive
     */
    public void deposit(final double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Deposit amount must be positive.");
        }
        balance += amount;
    }

    /**
     * Attempts to withdraw the specified amount from the bank account. Withdrawal
     * will fail if it would result in a negative balance.
     *
     * @param amount the amount to withdraw; must be positive
     * @return {@code true} if the withdrawal succeeded, {@code false} if insufficient funds
     * @throws IllegalArgumentException if amount is not positive
     */
    public boolean withdraw(final double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Withdraw amount must be positive.");
        }
        if (amount > balance) {
            return false;
        }
        balance -= amount;
        return true;
    }

    /**
     * Returns the current balance of the bank account.
     *
     * @return the current balance
     */
    public double getBalance() {
        return balance;
    }
}
