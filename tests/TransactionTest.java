
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

class TransactionTest {

    @Test
    void testTransactionCreation() {
        LocalDateTime before = LocalDateTime.now();

        Transaction transaction = new Transaction(
                1,
                "ПЕРЕВОД",
                10,
                20,
                500,
                true
        );

        LocalDateTime after = LocalDateTime.now();

        assertEquals(1, transaction.getWorkerId());
        assertEquals("ПЕРЕВОД", transaction.getType());
        assertEquals(10, transaction.getFromAccountId());
        assertEquals(20, transaction.getToAccountId());
        assertEquals(500, transaction.getAmount());
        assertTrue(transaction.isSuccessful());

        assertNotNull(transaction.getDateTime());

        assertFalse(transaction.getDateTime().isBefore(before));
        assertFalse(transaction.getDateTime().isAfter(after));
    }

    @Test
    void testFailedTransaction() {
        Transaction transaction = new Transaction(
                2,
                "СНЯТИЕ",
                10,
                0,
                1000,
                false
        );

        assertFalse(transaction.isSuccessful());
    }

    @Test
    void testTransactionToString() {
        Transaction transaction = new Transaction(
                1,
                "ПОПОЛНЕНИЕ",
                10,
                0,
                500,
                true
        );

        String result = transaction.toString();

        assertTrue(result.contains("ПОПОЛНЕНИЕ"));
        assertTrue(result.contains("500"));
        assertTrue(result.contains("УСПЕШНО"));
    }
}
