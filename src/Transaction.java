
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Transaction {

    private final LocalDateTime dateTime;
    private final int workerId;
    private final String type;
    private final int fromAccountId;
    private final int toAccountId;
    private final long amount;
    private final boolean successful;

    public Transaction(
            int workerId,
            String type,
            int fromAccountId,
            int toAccountId,
            long amount,
            boolean successful
    ) {

        this.dateTime = LocalDateTime.now();
        this.workerId = workerId;
        this.type = type;
        this.fromAccountId = fromAccountId;
        this.toAccountId = toAccountId;
        this.amount = amount;
        this.successful = successful;
    }

    public LocalDateTime getDateTime() {
        return dateTime;
    }

    public int getWorkerId() {
        return workerId;
    }

    public String getType() {
        return type;
    }

    public int getFromAccountId() {
        return fromAccountId;
    }

    public int getToAccountId() {
        return toAccountId;
    }

    public long getAmount() {
        return amount;
    }

    public boolean isSuccessful() {
        return successful;
    }

    // Формирование текстового представления транзакции
    @Override
    public String toString() {

        String status = successful ? "УСПЕШНО" : "ОТКЛОНЕНО";

        String time = dateTime.format(
                DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm:ss")
        );

        return "[" + time + "] "
                + "Работник " + workerId
                + " | " + type
                + " | Счёт " + fromAccountId
                + " | Счёт " + toAccountId
                + " | Сумма: " + amount
                + " | " + status;
    }
}
