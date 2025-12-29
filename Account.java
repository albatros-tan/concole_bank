import java.util.Random;

public abstract class Account {
    private final int accountNumberLength = 12;
    private static final String CHARACTERS = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
    private String accountNumber;
    private double balance = 0.0;
    private Customer owner;

    Account(Customer owner) {
        this.accountNumber = generateAccountNumber();
        this.owner = owner;
    }

    private String generateAccountNumber() {
        Random random = new Random();
        StringBuilder sb = new StringBuilder(this.accountNumberLength);
        for (int i = 0; i < this.accountNumberLength; i++) {
            int index = random.nextInt(CHARACTERS.length());
            sb.append(CHARACTERS.charAt(index));
        }
        return sb.toString();
    }

    public boolean checkOwner(Customer customer) {
        if (this.owner == customer) {
            return true;
        }
        return false;
    }

    public void printAccount() {
        System.out.println("Номер счета: " + getAccountNumber());
        System.out.println("Баланс: " + getBalance());
        this.owner.printCustomer();
        System.out.println("---------".repeat(8));
    }

    public String getAccountNumber() {
        return this.accountNumber;
    }

    public double getBalance() {
        return this.balance;
    }

    public void reduceBalance(double amount) {
        this.balance -= amount;
    }

    public boolean deposit(double amount, Transaction transaction) {
        if (amount < 0) {
            transaction.setMassage("amount должен быть > 0");
            return false;
        }
        this.balance += amount;
        return true;
    }

    public boolean transfer(Account to, double amount, Transaction transaction) {
        boolean result = withdraw(amount, transaction);
        if (result == false) {
            return false;
        }
        result = to.deposit(amount, transaction);
        if (result == false) {
            this.balance += amount;
            return false;
        }
        return true;
    }

    abstract boolean withdraw(double amount, Transaction transaction);
}
