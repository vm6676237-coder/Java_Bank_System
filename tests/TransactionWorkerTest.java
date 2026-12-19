
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class TransactionWorkerTest {

    @Test
    void testWorkersWithTransfersOnly() throws InterruptedException {

        Bank bank = new Bank();

        bank.createAccount(1, 10000);
        bank.createAccount(2, 10000);
        bank.createAccount(3, 10000);
        bank.createAccount(4, 10000);
        bank.createAccount(5, 10000);

        long initialTotal = bank.getTotalBalance();

        int workersCount = 5;
        int operationsPerWorker = 1000;

        List<Thread> threads = new ArrayList<>();

        for (int i = 0; i < workersCount; i++) {

            TransactionWorker worker = new TransactionWorker(
                    bank,
                    operationsPerWorker,
                    i + 1,
                    true
            );

            Thread thread = new Thread(worker);

            threads.add(thread);
            thread.start();
        }

        for (Thread thread : threads) {
            thread.join();
        }

        assertEquals(initialTotal, bank.getTotalBalance());

        assertFalse(bank.hasNegativeBalances());

        assertEquals(
                workersCount * operationsPerWorker,
                bank.getTransactionLog().size()
        );
    }

    @Test
    void testWorkersWithDifferentOperations() throws InterruptedException {

        Bank bank = new Bank();

        bank.createAccount(1, 10000);
        bank.createAccount(2, 10000);
        bank.createAccount(3, 10000);
        bank.createAccount(4, 10000);

        int workersCount = 5;
        int operationsPerWorker = 500;

        List<Thread> threads = new ArrayList<>();

        for (int i = 0; i < workersCount; i++) {

            TransactionWorker worker = new TransactionWorker(
                    bank,
                    operationsPerWorker,
                    i + 1
            );

            Thread thread = new Thread(worker);

            threads.add(thread);
            thread.start();
        }

        for (Thread thread : threads) {
            thread.join();
        }

        assertFalse(bank.hasNegativeBalances());

        assertEquals(
                workersCount * operationsPerWorker,
                bank.getTransactionLog().size()
        );
    }

    @Test
    void testWorkerNeedsAtLeastTwoAccounts() {

        Bank bank = new Bank();

        bank.createAccount(1, 1000);

        TransactionWorker worker = new TransactionWorker(
                bank,
                100,
                1
        );

        assertThrows(
                IllegalStateException.class,
                worker::run
        );
    }
}
