public class DebitAccount extends Account {
    DebitAccount(Customer owner) {
        super(owner);
    }

    @Override
    public boolean withdraw(double amount, Transaction transaction) {
        double balance = getBalance();
        if (balance <= 0) {
            transaction.setMassage("Баланс должен быть > 0");
            return false;
        }
        if (amount < 0) {
            transaction.setMassage("amount должен быть больше нуля");
            return false;
        }
        if (balance < amount) {
            transaction.setMassage("Недостаточный баланс");
            return false;
        }
        reduceBalance(amount);
        return true;
    }

    public void printAccount() {
        System.out.println("---------".repeat(8));
        System.out.println("Тип счета: дебитовый");
        super.printAccount();
    }

}
