public class CreditAccount extends Account {
    private double creditLimit;

    CreditAccount(Customer owner, double creditLimit) {
        super(owner);
        this.creditLimit = creditLimit;
    }

    @Override
    public boolean withdraw(double amount, Transaction transaction) {
        double balance = getBalance();
        if (balance - amount <= -1 * creditLimit) {
            transaction.setMassage("Кредитный лимит исчерпан");
            return false;
        }
        if (amount < 0) {
            transaction.setMassage("amount должен быть больше нуля");
            return false;
        }
        reduceBalance(amount);
        return true;
    }

    @Override
    public void printAccount() {
        System.out.println("---------".repeat(8));
        System.out.println("Тип счета: кредитный");
        super.printAccount();
    }

}
