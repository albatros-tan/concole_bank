import java.time.Instant;

public class Transaction {
    private TypeTransaction type;
    private double amount;
    private String fromAccountNumber;
    private String toAccountNumber;
    private Instant timestamp = Instant.now();
    private boolean success = false;
    private String message = "Ok";

    Transaction(
            TypeTransaction type,
            double amount,
            String fromAccountNumber,
            String toAccountNumber) {
        this.type = type;
        this.amount = amount;
        this.fromAccountNumber = fromAccountNumber;
        this.toAccountNumber = toAccountNumber;
    }

    public void setMassage(String message) {
        this.message = message;
    }

    public void setSuccess(boolean success) {
        this.success = success;
    }

    public boolean getSuccess() {
        return this.success;
    }

    static public void printHeadReport() {
        System.out.print("Тип счета    |Откуда      |Куда        ");
        System.out.println("Время транзакции |Успех       |Служебное сообщение");
        System.out.println("----------".repeat(8));
    }

    public void printTransaction() {
        System.out.print(this.type + "     | " + this.fromAccountNumber + " | ");
        System.out.print(this.toAccountNumber + " | " + this.timestamp + " | ");
        System.out.println(this.success + " | " + this.message + " | ");
        System.out.println("----------".repeat(8));
    }
}
