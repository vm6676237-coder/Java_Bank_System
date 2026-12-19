
import java.util.List;
import java.util.Scanner;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class Main {

    private static final Scanner scanner = new Scanner(System.in);

    private static final Bank bank = new Bank();

    // =========================================
    // ГЛАВНОЕ МЕНЮ
    // =========================================

    public static void main(String[] args) {

        initializeBank();

        System.out.println();
        System.out.println("========================================");
        System.out.println("          BANKING SYSTEM");
        System.out.println("========================================");
        System.out.println("Банковская система успешно запущена!");

        boolean running = true;

        while (running) {

            printMainMenu();

            int choice = readInt("Выберите действие: ");

            switch (choice) {

                case 1:
                    login();
                    break;

                case 2:
                    createNewAccount();
                    break;

                case 3:
                    showAllAccounts();
                    break;

                case 4:
                    runSimulation();
                    break;

                case 5:
                    showTransactionLog();
                    break;

                case 6:
                    showBankReport();
                    break;

                case 7:
                    runTransferTest();
                    break;

                case 0:
                    running = false;
                    System.out.println();
                    System.out.println("Спасибо за использование BANKING SYSTEM!");
                    System.out.println("До свидания!");
                    break;

                default:
                    System.out.println("Неверный пункт меню!");
            }
        }

        scanner.close();
    }

    // =========================================
    // СОЗДАНИЕ НАЧАЛЬНЫХ СЧЕТОВ
    // =========================================

    private static void initializeBank() {

        for (int i = 1; i <= 5; i++) {
            bank.createAccount(i, 10000);
        }
    }

    // =========================================
    // ГЛАВНОЕ МЕНЮ
    // =========================================

    private static void printMainMenu() {

        System.out.println();
        System.out.println("========================================");
        System.out.println("               ГЛАВНОЕ МЕНЮ");
        System.out.println("========================================");

        System.out.println("1. Войти в личный кабинет");
        System.out.println("2. Создать новый банковский счёт");
        System.out.println("3. Посмотреть все счета");
        System.out.println("4. Запустить многопоточную симуляцию");
        System.out.println("5. Посмотреть журнал транзакций");
        System.out.println("6. Посмотреть отчёт банка");
        System.out.println("7. Проверить сохранение денег при переводах");
        System.out.println("0. Выход");

        System.out.println("----------------------------------------");
    }

    // =========================================
    // ВХОД В ЛИЧНЫЙ КАБИНЕТ
    // =========================================

    private static void login() {

        System.out.println();
        System.out.println("========================================");
        System.out.println("             ВХОД В СИСТЕМУ");
        System.out.println("========================================");

        int accountId = readInt("Введите номер счёта: ");

        BankAccount account = bank.getAccount(accountId);

        if (account == null) {

            System.out.println("Счёт не найден!");
            return;
        }

        System.out.println();
        System.out.println("Вход выполнен успешно!");
        System.out.println("Добро пожаловать!");

        personalCabinet(account);
    }

    // =========================================
    // ЛИЧНЫЙ КАБИНЕТ
    // =========================================

    private static void personalCabinet(BankAccount account) {

        boolean running = true;

        while (running) {

            System.out.println();
            System.out.println("========================================");
            System.out.println("             ЛИЧНЫЙ КАБИНЕТ");
            System.out.println("========================================");

            System.out.println("Пользователь: Счёт №"
                    + account.getAccountId());

            System.out.println("Текущий баланс: "
                    + account.getBalance());

            System.out.println("----------------------------------------");

            System.out.println("1. Посмотреть баланс");
            System.out.println("2. Пополнить счёт");
            System.out.println("3. Снять деньги");
            System.out.println("4. Перевести деньги");
            System.out.println("5. История моих операций");
            System.out.println("0. Выйти из личного кабинета");

            System.out.println("----------------------------------------");

            int choice = readInt("Выберите действие: ");

            switch (choice) {

                case 1:
                    showBalance(account);
                    break;

                case 2:
                    depositMoney(account);
                    break;

                case 3:
                    withdrawMoney(account);
                    break;

                case 4:
                    transferMoney(account);
                    break;

                case 5:
                    showPersonalHistory(account);
                    break;

                case 0:
                    running = false;
                    System.out.println("Вы вышли из личного кабинета.");
                    break;

                default:
                    System.out.println("Неверный пункт меню!");
            }
        }
    }

    // =========================================
    // ПРОСМОТР БАЛАНСА
    // =========================================

    private static void showBalance(BankAccount account) {

        System.out.println();
        System.out.println("========================================");
        System.out.println("             МОЙ БАЛАНС");
        System.out.println("========================================");

        System.out.println("Номер счёта: "
                + account.getAccountId());

        System.out.println("Доступные средства: "
                + account.getBalance());

    }

    // =========================================
    // ПОПОЛНЕНИЕ СЧЁТА
    // =========================================

    private static void depositMoney(BankAccount account) {

        System.out.println();
        System.out.println("========================================");
        System.out.println("             ПОПОЛНЕНИЕ");
        System.out.println("========================================");

        long amount = readLong("Введите сумму пополнения: ");

        boolean success = bank.deposit(
                account.getAccountId(),
                amount,
                0
        );

        if (success) {

            System.out.println("Счёт успешно пополнен!");
            System.out.println("Новый баланс: "
                    + account.getBalance());

        } else {

            System.out.println("Не удалось выполнить пополнение.");
            System.out.println("Проверьте введённую сумму.");
        }
    }

    // =========================================
    // СНЯТИЕ ДЕНЕГ
    // =========================================

    private static void withdrawMoney(BankAccount account) {

        System.out.println();
        System.out.println("========================================");
        System.out.println("              СНЯТИЕ ДЕНЕГ");
        System.out.println("========================================");

        long amount = readLong("Введите сумму снятия: ");

        boolean success = bank.withdraw(
                account.getAccountId(),
                amount,
                0
        );

        if (success) {

            System.out.println("Деньги успешно сняты!");
            System.out.println("Новый баланс: "
                    + account.getBalance());

        } else {

            System.out.println("Операция отклонена!");
            System.out.println("Возможно, недостаточно средств.");
        }
    }

    // =========================================
    // ПЕРЕВОД ДЕНЕГ
    // =========================================

    private static void transferMoney(BankAccount account) {

        System.out.println();
        System.out.println("========================================");
        System.out.println("          ПЕРЕВОД ДЕНЕЖНЫХ СРЕДСТВ");
        System.out.println("========================================");

        int targetId = readInt("Введите номер счёта получателя: ");

        if (targetId == account.getAccountId()) {

            System.out.println("Нельзя перевести деньги самому себе!");
            return;
        }

        BankAccount target = bank.getAccount(targetId);

        if (target == null) {

            System.out.println("Счёт получателя не найден!");
            return;
        }

        long amount = readLong("Введите сумму перевода: ");

        boolean success = bank.transfer(
                account.getAccountId(),
                targetId,
                amount,
                0
        );

        if (success) {

            System.out.println();
            System.out.println("Перевод успешно выполнен!");

            System.out.println("Отправитель: "
                    + account.getAccountId());

            System.out.println("Получатель: "
                    + targetId);

            System.out.println("Сумма перевода: "
                    + amount);

            System.out.println("Ваш новый баланс: "
                    + account.getBalance());

        } else {

            System.out.println("Перевод отклонён!");
            System.out.println("Проверьте баланс и сумму.");
        }
    }

    // =========================================
    // ИСТОРИЯ ОПЕРАЦИЙ ПОЛЬЗОВАТЕЛЯ
    // =========================================

    private static void showPersonalHistory(BankAccount account) {

        System.out.println();
        System.out.println("========================================");
        System.out.println("          ИСТОРИЯ МОИХ ОПЕРАЦИЙ");
        System.out.println("========================================");

        List<Transaction> transactions =
                bank.getTransactionLog();

        int count = 0;

        for (Transaction transaction : transactions) {

            if (transaction.getFromAccountId()
                    == account.getAccountId()
                    || transaction.getToAccountId()
                    == account.getAccountId()) {

                System.out.println(transaction);
                count++;
            }
        }

        if (count == 0) {
            System.out.println("Операций пока нет.");
        }

        System.out.println("----------------------------------------");
        System.out.println("Всего операций: " + count);
    }

    // =========================================
    // СОЗДАНИЕ НОВОГО СЧЁТА
    // =========================================

    private static void createNewAccount() {

        System.out.println();
        System.out.println("========================================");
        System.out.println("          СОЗДАНИЕ НОВОГО СЧЁТА");
        System.out.println("========================================");

        int newId = 1;

        for (BankAccount account : bank.getAccounts()) {
            newId = Math.max(newId, account.getAccountId() + 1);
        }

        long initialBalance = readLong(
                "Введите начальный баланс: "
        );

        if (initialBalance < 0) {
            System.out.println("Баланс не может быть отрицательным!");
            return;
        }

        try {

            bank.createAccount(newId, initialBalance);

            System.out.println();
            System.out.println("Банковский счёт успешно создан!");
            System.out.println("Номер вашего счёта: " + newId);
            System.out.println("Начальный баланс: " + initialBalance);

        } catch (IllegalArgumentException exception) {

            System.out.println("Ошибка создания счёта: "
                    + exception.getMessage());
        }
    }

    // =========================================
    // ПРОСМОТР ВСЕХ СЧЕТОВ
    // =========================================

    private static void showAllAccounts() {

        System.out.println();
        System.out.println("========================================");
        System.out.println("             ВСЕ СЧЕТА БАНКА");
        System.out.println("========================================");

        for (BankAccount account : bank.getAccounts()) {

            System.out.println(
                    "Счёт №" + account.getAccountId()
                            + " | Баланс: " + account.getBalance()
            );
        }

        System.out.println("----------------------------------------");

        System.out.println("Общая сумма средств: "
                + bank.getTotalBalance());
    }

    // =========================================
    // ЖУРНАЛ ВСЕХ ТРАНЗАКЦИЙ
    // =========================================

    private static void showTransactionLog() {

        System.out.println();
        System.out.println("========================================");
        System.out.println("           ЖУРНАЛ ТРАНЗАКЦИЙ");
        System.out.println("========================================");

        List<Transaction> transactions =
                bank.getTransactionLog();

        if (transactions.isEmpty()) {

            System.out.println("Транзакций пока нет.");
            return;
        }

        for (Transaction transaction : transactions) {
            System.out.println(transaction);
        }

        System.out.println("----------------------------------------");
        System.out.println("Всего операций: " + transactions.size());
    }

    // =========================================
    // ОТЧЁТ БАНКА
    // =========================================

    private static void showBankReport() {

        System.out.println();
        System.out.println("========================================");
        System.out.println("             ОТЧЁТ БАНКА");
        System.out.println("========================================");

        List<Transaction> transactions =
                bank.getTransactionLog();

        long successful = transactions.stream()
                .filter(Transaction::isSuccessful)
                .count();

        long failed = transactions.size() - successful;

        System.out.println("Количество счетов: "
                + bank.getAccounts().size());

        System.out.println("Всего операций: "
                + transactions.size());

        System.out.println("Успешных операций: "
                + successful);

        System.out.println("Отклонённых операций: "
                + failed);

        System.out.println("Общая сумма на счетах: "
                + bank.getTotalBalance());

        System.out.println("Отрицательные балансы: "
                + (bank.hasNegativeBalances() ? "ОБНАРУЖЕНЫ" : "ОТСУТСТВУЮТ"));

        System.out.println("----------------------------------------");

        showAllAccounts();
    }

    // =========================================
    // МНОГОПОТОЧНАЯ СИМУЛЯЦИЯ
    // =========================================

    private static void runSimulation() {

        System.out.println();
        System.out.println("========================================");
        System.out.println("       МНОГОПОТОЧНАЯ СИМУЛЯЦИЯ");
        System.out.println("========================================");

        int workersCount = readInt(
                "Количество работников: "
        );

        int operationsPerWorker = readInt(
                "Количество операций на работника: "
        );

        if (workersCount <= 0 || operationsPerWorker <= 0) {

            System.out.println("Количество должно быть больше нуля!");
            return;
        }

        long initialTotal = bank.getTotalBalance();

        try {

            executeWorkers(
                    bank,
                    workersCount,
                    operationsPerWorker,
                    false
            );

            System.out.println();
            System.out.println("Все работники завершили работу!");

            long finalTotal = bank.getTotalBalance();

            System.out.println("Всего операций: "
                    + (long) workersCount * operationsPerWorker);

            System.out.println("Начальная сумма: " + initialTotal);
            System.out.println("Итоговая сумма: " + finalTotal);

        } catch (InterruptedException exception) {

            Thread.currentThread().interrupt();

            System.out.println("Симуляция была прервана.");
        }
    }

    // =========================================
    // ПРОВЕРКА СОХРАНЕНИЯ ДЕНЕГ
    // =========================================

    private static void runTransferTest() {

        System.out.println();
        System.out.println("========================================");
        System.out.println("       ПРОВЕРКА СОХРАНЕНИЯ ДЕНЕГ");
        System.out.println("========================================");

        int workersCount = readInt(
                "Количество работников: "
        );

        int operationsPerWorker = readInt(
                "Количество переводов на работника: "
        );

        if (workersCount <= 0 || operationsPerWorker <= 0) {

            System.out.println("Количество должно быть больше нуля!");
            return;
        }

        long initialTotal = bank.getTotalBalance();

        try {

            executeWorkers(
                    bank,
                    workersCount,
                    operationsPerWorker,
                    true
            );

            long finalTotal = bank.getTotalBalance();

            System.out.println();
            System.out.println("ПРОВЕРКА ЗАВЕРШЕНА");

            System.out.println("Начальная сумма: " + initialTotal);
            System.out.println("Итоговая сумма: " + finalTotal);

            if (initialTotal == finalTotal) {

                System.out.println(
                        "Сохранение денежных средств: УСПЕШНО"
                );

            } else {

                System.out.println(
                        "ОШИБКА: общая сумма денежных средств изменилась!"
                );
            }

            System.out.println("Отрицательные балансы: "
                    + (bank.hasNegativeBalances() ? "ОБНАРУЖЕНЫ" : "ОТСУТСТВУЮТ"));

        } catch (InterruptedException exception) {

            Thread.currentThread().interrupt();

            System.out.println("Проверка была прервана.");
        }
    }

    // =========================================
    // ЗАПУСК ПОТОКОВ
    // =========================================

    private static void executeWorkers(
            Bank bank,
            int workersCount,
            int operationsPerWorker,
            boolean transfersOnly
    ) throws InterruptedException {

        ExecutorService executor =
                Executors.newFixedThreadPool(workersCount);

        for (int i = 1; i <= workersCount; i++) {

            TransactionWorker worker =
                    new TransactionWorker(
                            bank,
                            operationsPerWorker,
                            i,
                            transfersOnly
                    );

            executor.submit(worker);
        }

        executor.shutdown();

        boolean finished = executor.awaitTermination(
                2,
                TimeUnit.MINUTES
        );

        if (!finished) {

            executor.shutdownNow();

            throw new IllegalStateException(
                    "Работники не завершили работу вовремя!"
            );
        }
    }

    // =========================================
    // БЕЗОПАСНЫЙ ВВОД ЦЕЛЫХ ЧИСЕЛ
    // =========================================

    private static int readInt(String message) {

        while (true) {

            System.out.print(message);

            try {

                return Integer.parseInt(scanner.nextLine().trim());

            } catch (NumberFormatException exception) {

                System.out.println(
                        "Ошибка! Введите целое число."
                );
            }
        }
    }

    private static long readLong(String message) {

        while (true) {

            System.out.print(message);

            try {

                return Long.parseLong(scanner.nextLine().trim());

            } catch (NumberFormatException exception) {

                System.out.println(
                        "Ошибка! Введите целое число."
                );
            }
        }
    }
}
