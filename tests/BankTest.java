
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BankTest {

    @Test
    void testCreateAccount() {
        Bank bank = new Bank();

        bank.createAccount(1, 1000);

        assertNotNull(bank.getAccount(1));
        assertEquals(1000, bank.getAccount(1).getBalance());
    }

    @Test
    void testDuplicateAccount() {
        Bank bank = new Bank();

        bank.createAccount(1, 1000);

        assertThrows(
                IllegalArgumentException.class,
                () -> bank.createAccount(1, 2000)
        );
    }

    @Test
    void testGetMissingAccount() {
        Bank bank = new Bank();

        assertNull(bank.getAccount(100));
    }

    @Test
    void testGetAccounts() {
        Bank bank = new Bank();

        bank.createAccount(3, 3000);
        bank.createAccount(1, 1000);
        bank.createAccount(2, 2000);

        assertEquals(3, bank.getAccounts().size());

        assertEquals(
                1,
                bank.getAccounts().get(0).getAccountId()
        );
    }

    @Test
    void testDeposit() {
        Bank bank = new Bank();
        bank.createAccount(1, 1000);

        assertTrue(bank.deposit(1, 500, 1));
        assertEquals(1500, bank.getAccount(1).getBalance());
    }

    @Test
    void testWithdraw() {
        Bank bank = new Bank();
        bank.createAccount(1, 1000);

        assertTrue(bank.withdraw(1, 400, 1));
        assertEquals(600, bank.getAccount(1).getBalance());
    }

    @Test
    void testWithdrawMoreThanBalance() {
        Bank bank = new Bank();
        bank.createAccount(1, 1000);

        assertFalse(bank.withdraw(1, 1500, 1));
        assertEquals(1000, bank.getAccount(1).getBalance());
    }

    @Test
    void testDepositToMissingAccount() {
        Bank bank = new Bank();

        assertFalse(bank.deposit(100, 500, 1));
    }

    @Test
    void testTransfer() {
        Bank bank = new Bank();

        bank.createAccount(1, 10000);
        bank.createAccount(2, 5000);

        assertTrue(bank.transfer(1, 2, 2000, 1));

        assertEquals(8000, bank.getAccount(1).getBalance());
        assertEquals(7000, bank.getAccount(2).getBalance());
    }

    @Test
    void testTransferMoreThanBalance() {
        Bank bank = new Bank();

        bank.createAccount(1, 1000);
        bank.createAccount(2, 500);

        assertFalse(bank.transfer(1, 2, 2000, 1));

        assertEquals(1000, bank.getAccount(1).getBalance());
        assertEquals(500, bank.getAccount(2).getBalance());
    }

    @Test
    void testTransferToSameAccount() {
        Bank bank = new Bank();

        bank.createAccount(1, 1000);

        assertFalse(bank.transfer(1, 1, 500, 1));
        assertEquals(1000, bank.getAccount(1).getBalance());
    }

    @Test
    void testTotalBalanceAfterTransfer() {
        Bank bank = new Bank();

        bank.createAccount(1, 10000);
        bank.createAccount(2, 5000);
        bank.createAccount(3, 3000);

        long initialTotal = bank.getTotalBalance();

        bank.transfer(1, 2, 2000, 1);
        bank.transfer(3, 1, 1000, 2);

        assertEquals(initialTotal, bank.getTotalBalance());
    }

    @Test
    void testNoNegativeBalances() {
        Bank bank = new Bank();

        bank.createAccount(1, 1000);
        bank.createAccount(2, 2000);

        bank.transfer(1, 2, 500, 1);
        bank.withdraw(2, 1000, 1);

        assertFalse(bank.hasNegativeBalances());
    }

    @Test
    void testTransactionLog() {
        Bank bank = new Bank();

        bank.createAccount(1, 1000);
        bank.deposit(1, 500, 1);
        bank.withdraw(1, 200, 1);

        assertEquals(2, bank.getTransactionLog().size());
    }

    @Test
    void testFailedTransactionIsLogged() {
        Bank bank = new Bank();

        bank.createAccount(1, 1000);

        assertFalse(bank.withdraw(1, 2000, 1));

        assertEquals(1, bank.getTransactionLog().size());

        assertFalse(
                bank.getTransactionLog().get(0).isSuccessful()
        );
    }
}
