
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;

public class Bank {

    private final ConcurrentHashMap<Integer, BankAccount> accounts =
            new ConcurrentHashMap<>();

    private final ConcurrentLinkedQueue<Transaction> transactionLog =
            new ConcurrentLinkedQueue<>();

    public void createAccount(int accountId, long initialBalance) {

        BankAccount account = new BankAccount(
                accountId,
                initialBalance
        );

        if (accounts.putIfAbsent(accountId, account) != null) {
            throw new IllegalArgumentException(
                    "Счёт уже существует!"
            );
        }
    }

    public BankAccount getAccount(int accountId) {
        return accounts.get(accountId);
    }

    public List<BankAccount> getAccounts() {

        List<BankAccount> result =
                new ArrayList<>(accounts.values());

        result.sort(
                Comparator.comparingInt(BankAccount::getAccountId)
        );

        return result;
    }

    public boolean deposit(int accountId, long amount, int workerId) {

        BankAccount account = getAccount(accountId);

        boolean success = account != null
                && account.deposit(amount);

        addTransaction(
                workerId, "ПОПОЛНЕНИЕ",
                accountId, 0, amount, success
        );

        return success;
    }

    public boolean withdraw(int accountId, long amount, int workerId) {

        BankAccount account = getAccount(accountId);

        boolean success = account != null
                && account.withdraw(amount);

        addTransaction(
                workerId, "СНЯТИЕ",
                accountId, 0, amount, success
        );

        return success;
    }

    public boolean transfer(
            int fromId,
            int toId,
            long amount,
            int workerId
    ) {

        BankAccount from = getAccount(fromId);
        BankAccount to = getAccount(toId);

        boolean success = false;

        if (from != null && to != null
                && fromId != toId && amount > 0) {

            BankAccount first = fromId < toId ? from : to;
            BankAccount second = fromId < toId ? to : from;

            synchronized (first) {
                synchronized (second) {

                    if (from.getBalance() >= amount) {

                        if (from.withdraw(amount)) {

                            if (to.deposit(amount)) {
                                success = true;
                            } else {
                                from.deposit(amount);
                            }
                        }
                    }
                }
            }
        }

        addTransaction(
                workerId, "ПЕРЕВОД",
                fromId, toId, amount, success
        );

        return success;
    }

    private void addTransaction(
            int workerId,
            String type,
            int fromId,
            int toId,
            long amount,
            boolean success
    ) {

        transactionLog.add(
                new Transaction(
                        workerId,
                        type,
                        fromId,
                        toId,
                        amount,
                        success
                )
        );
    }

    public List<Transaction> getTransactionLog() {
        return new ArrayList<>(transactionLog);
    }

    public long getTotalBalance() {

        long total = 0;

        for (BankAccount account : getAccounts()) {
            total = Math.addExact(
                    total,
                    account.getBalance()
            );
        }

        return total;
    }

    public boolean hasNegativeBalances() {

        for (BankAccount account : getAccounts()) {
            if (account.getBalance() < 0) {
                return true;
            }
        }

        return false;
    }
}
