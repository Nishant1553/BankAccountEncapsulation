package com.bankTest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.example.BankAccount;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Unit tests for the BankAccount class.
 */
public class BankAccountTest {

    /**
     * Constant representing a typical initial balance for tests.
     */
    private static final double INITIAL_BALANCE = 100.0;

    /**
     * Constant representing a typical withdrawal amount for tests.
     */
    private static final double WITHDRAW_AMOUNT = 40.0;

    /**
     * Constant representing a magic number example of a negative amount.
     */
    private static final double NEGATIVE_AMOUNT = -10.0;

    /**
     * BankAccount instance to be used for testing.
     */
    private BankAccount account;

    /**
     * Sets up a fresh BankAccount before each test.
     */
    @BeforeEach
    void setup() {
        account = new BankAccount();
    }

    /**
     * Tests that a new account has zero balance.
     */
    @Test
    void testInitialBalanceZero() {
        assertEquals(0, account.getBalance());
    }

    /**
     * Tests that depositing increases the balance.
     */
    @Test
    void testDepositIncreasesBalance() {
        account.deposit(INITIAL_BALANCE);
        assertEquals(INITIAL_BALANCE, account.getBalance());
    }

    /**
     * Tests withdrawal reduces balance correctly.
     */
    @Test
    void testWithdrawDecreasesBalance() {
        account.deposit(INITIAL_BALANCE);
        assertTrue(account.withdraw(WITHDRAW_AMOUNT));
        assertEquals(INITIAL_BALANCE - WITHDRAW_AMOUNT, account.getBalance());
    }

    /**
     * Tests withdrawing more than balance fails.
     */
    @Test
    void testWithdrawOverdrawNotAllowed() {
        account.deposit(INITIAL_BALANCE / 2);
        assertFalse(account.withdraw(INITIAL_BALANCE));
        assertEquals(INITIAL_BALANCE / 2, account.getBalance());
    }

    /**
     * Tests depositing a negative amount throws an exception.
     */
    @Test
    void testDepositNegativeThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> account.deposit(NEGATIVE_AMOUNT));
    }

    /**
     * Tests withdrawing a negative amount throws an exception.
     */
    @Test
    void testWithdrawNegativeThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> account.withdraw(NEGATIVE_AMOUNT));
    }

    /**
     * Tests that creating an account with negative initial balance throws an exception.
     */
    @Test
    void testInitialNegativeBalanceThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> new BankAccount(-INITIAL_BALANCE));
    }
}
