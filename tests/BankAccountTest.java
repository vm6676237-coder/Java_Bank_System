
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BankAccountTest {

    @Test
    void testCreateAccount() {
        BankAccount account = new BankAccount(1, 1000);

        assertEquals(1, account.getAccountId());
        assertEquals(1000, account.getBalance());
    }

    @Test
    void testNegativeInitialBalance() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new BankAccount(1, -100)
        );
    }

    @Test
    void testDeposit() {
        BankAccount account = new BankAccount(1, 1000);

        assertTrue(account.deposit(500));
        assertEquals(1500, account.getBalance());
    }

    @Test
    void testInvalidDeposit() {
        BankAccount account = new BankAccount(1, 1000);

        assertFalse(account.deposit(0));
        assertFalse(account.deposit(-100));
        assertEquals(1000, account.getBalance());
    }

    @Test
    void testWithdraw() {
        BankAccount account = new BankAccount(1, 1000);

        assertTrue(account.withdraw(400));
        assertEquals(600, account.getBalance());
    }

    @Test
    void testWithdrawMoreThanBalance() {
        BankAccount account = new BankAccount(1, 1000);

        assertFalse(account.withdraw(1500));
        assertEquals(1000, account.getBalance());
    }

    @Test
    void testInvalidWithdraw() {
        BankAccount account = new BankAccount(1, 1000);

        assertFalse(account.withdraw(0));
        assertFalse(account.withdraw(-100));
        assertEquals(1000, account.getBalance());
    }

    @Test
    void testDepositOverflow() {
        BankAccount account =
                new BankAccount(1, Long.MAX_VALUE);

        assertFalse(account.deposit(1));
        assertEquals(Long.MAX_VALUE, account.getBalance());
    }
}
