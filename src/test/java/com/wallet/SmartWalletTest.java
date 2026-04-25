package com.wallet;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class SmartWalletTest {
    SmartWallet wallet;

    @BeforeEach
    void setUp() {
        wallet = new SmartWallet("Standard");
    }

    @Test
    void testDepositValid() {
        assertTrue(wallet.deposit(50));
        assertEquals(50, wallet.getBalance());
    }

    @Test
    void testDepositExact100NoCashback() {
        wallet.deposit(100);
        assertEquals(100, wallet.getBalance());
    }

    @Test
    void testDepositWithCashback() {
        wallet.deposit(200); // 200 + 1% = 202
        assertEquals(202, wallet.getBalance());
    }

    @Test
    void testDepositLimitStandard() {
        wallet.deposit(4900);
        assertFalse(wallet.deposit(150)); // Fallaría porque supera 5000
    }

    @Test
    void testDepositNegative() {
        assertFalse(wallet.deposit(-10));
    }

    @Test
    void testWithdrawInsufficientBalance() {
        wallet.deposit(50);
        assertFalse(wallet.withdraw(100));
    }

    @Test
    void testWithdrawToZeroInactivates() {
        wallet.deposit(100);
        wallet.withdraw(100);
        assertFalse(wallet.isActive());
    }

    @Test
    void testWithdrawNegativeOrZero() {
        wallet.deposit(50);
        assertFalse(wallet.withdraw(0));
        assertFalse(wallet.withdraw(-5));
    }
}