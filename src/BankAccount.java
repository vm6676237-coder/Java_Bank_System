
public class BankAccount {

    private final int accountId;
    private long balance;

    // Конструктор банковского счёта
    public BankAccount(int accountId, long initialBalance) {

        if (initialBalance < 0) {
            throw new IllegalArgumentException(
                    "Начальный баланс не может быть отрицательным!"
            );
        }

        this.accountId = accountId;
        this.balance = initialBalance;
    }

    // Получение номера счёта
    public int getAccountId() {
        return accountId;
    }

    // Получение баланса
    public synchronized long getBalance() {
        return balance;
    }

    // Пополнение счёта
    public synchronized boolean deposit(long amount) {

        if (amount <= 0) {
            return false;
        }

        if (Long.MAX_VALUE - balance < amount) {
            return false;
        }

        balance += amount;

        return true;
    }

    // Снятие денег со счёта
    public synchronized boolean withdraw(long amount) {

        if (amount <= 0 || amount > balance) {
            return false;
        }

        balance -= amount;

        return true;
    }
}
