
import java.util.List;

public class BankReport {

    public static void printReport(
            Bank bank,
            long initialTotal,
            String reportTitle
    ) {

        List<Transaction> transactions =
                bank.getTransactionLog();

        long successful = transactions.stream()
                .filter(Transaction::isSuccessful)
                .count();

        long failed = transactions.size() - successful;

        long transfers = transactions.stream()
                .filter(t -> t.getType().equals("ПЕРЕВОД"))
                .count();

        long successfulTransfers = transactions.stream()
                .filter(t ->
                        t.getType().equals("ПЕРЕВОД")
                                && t.isSuccessful()
                )
                .count();

        long finalTotal = bank.getTotalBalance();

        System.out.println();
        System.out.println("========================================");
        System.out.println(reportTitle);
        System.out.println("========================================");

        System.out.println("Количество счетов: "
                + bank.getAccounts().size());

        System.out.println("Всего операций: "
                + transactions.size());

        System.out.println("Успешных операций: "
                + successful);

        System.out.println("Неуспешных операций: "
                + failed);

        System.out.println("Всего переводов: "
                + transfers);

        System.out.println("Успешных переводов: "
                + successfulTransfers);

        System.out.println();
        System.out.println("БАЛАНСЫ СЧЕТОВ:");

        for (BankAccount account : bank.getAccounts()) {

            System.out.println(
                    "Счёт " + account.getAccountId()
                            + ": " + account.getBalance()
            );
        }

        System.out.println();
        System.out.println("Начальная сумма: "
                + initialTotal);

        System.out.println("Итоговая сумма: "
                + finalTotal);

        System.out.println();

        if (bank.hasNegativeBalances()) {
            System.out.println(
                    "Проверка отрицательных балансов: ОШИБКА"
            );
        } else {
            System.out.println(
                    "Проверка отрицательных балансов: УСПЕШНО"
            );
        }

        if (initialTotal == finalTotal) {
            System.out.println(
                    "Проверка сохранения денег: УСПЕШНО"
            );
        } else {
            System.out.println(
                    "Проверка сохранения денег: СУММЫ РАЗЛИЧАЮТСЯ"
            );
        }

        System.out.println("========================================");
    }

    // Вывод последних операций
    public static void printLastTransactions(
            Bank bank,
            int count
    ) {

        List<Transaction> transactions =
                bank.getTransactionLog();

        int start = Math.max(
                0,
                transactions.size() - count
        );

        System.out.println();
        System.out.println("ПОСЛЕДНИЕ ТРАНЗАКЦИИ:");

        for (int i = start; i < transactions.size(); i++) {

            System.out.println(transactions.get(i));
        }
    }
}
