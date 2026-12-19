
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

public class TransactionWorker implements Runnable {

    private final Bank bank;
    private final int operationsCount;
    private final int workerId;
    private final boolean transfersOnly;

    public TransactionWorker(
            Bank bank,
            int operationsCount,
            int workerId
    ) {

        this(bank, operationsCount, workerId, false);
    }

    public TransactionWorker(
            Bank bank,
            int operationsCount,
            int workerId,
            boolean transfersOnly
    ) {

        this.bank = bank;
        this.operationsCount = operationsCount;
        this.workerId = workerId;
        this.transfersOnly = transfersOnly;
    }

    @Override
    public void run() {

        List<BankAccount> accounts = bank.getAccounts();

        if (accounts.size() < 2) {
            throw new IllegalStateException(
                    "Для работы нужны минимум два счёта!"
            );
        }

        ThreadLocalRandom random =
                ThreadLocalRandom.current();

        for (int i = 0; i < operationsCount; i++) {

            // Выбираем случайный счёт
            int firstIndex = random.nextInt(accounts.size());

            BankAccount first = accounts.get(firstIndex);

            // Выбираем случайную сумму от 1 до 1000
            long amount = random.nextLong(1, 1001);

            // В режиме проверки выполняем только переводы
            if (transfersOnly) {

                int secondIndex = random.nextInt(
                        accounts.size() - 1
                );

                if (secondIndex >= firstIndex) {
                    secondIndex++;
                }

                BankAccount second = accounts.get(secondIndex);

                bank.transfer(
                        first.getAccountId(),
                        second.getAccountId(),
                        amount,
                        workerId
                );

                continue;
            }

            // Случайно выбираем одну из трёх операций
            int operation = random.nextInt(3);

            if (operation == 0) {

                // Пополнение
                bank.deposit(
                        first.getAccountId(),
                        amount,
                        workerId
                );

            } else if (operation == 1) {

                // Снятие
                bank.withdraw(
                        first.getAccountId(),
                        amount,
                        workerId
                );

            } else {

                // Перевод
                int secondIndex = random.nextInt(
                        accounts.size() - 1
                );

                if (secondIndex >= firstIndex) {
                    secondIndex++;
                }

                BankAccount second = accounts.get(secondIndex);

                bank.transfer(
                        first.getAccountId(),
                        second.getAccountId(),
                        amount,
                        workerId
                );
            }
        }

        System.out.println(
                "Работник " + workerId + " завершил работу."
        );
    }
}
