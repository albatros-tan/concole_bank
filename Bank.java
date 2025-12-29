import java.util.ArrayList;
import java.util.Scanner;

public class Bank {
    private int customerCounter = 0;
    private ArrayList<Customer> customers;
    private ArrayList<Account> accounts;
    private ArrayList<Transaction> transactions;

    public Bank() {
        customers = new ArrayList<>();
        accounts = new ArrayList<>();
        transactions = new ArrayList<>();
    }

    private Customer createCustomer(String fullName) {
        this.customerCounter++;
        Customer customer = new Customer(this.customerCounter, fullName);
        return customer;
    }

    private Customer findCustomer(int customerId) {
        for (Customer customer : this.customers) {
            if (customer != null && customer.getId() == customerId) {
                return customer;
            }
        }
        return null;
    }

    private Account findAccount(String accountNumber) {
        for (Account account : this.accounts) {
            if (account != null && accountNumber.equals(account.getAccountNumber())) {
                return account;
            }
        }
        return null;
    }

    private DebitAccount openDebitAccount(Customer customer) {
        DebitAccount account = new DebitAccount(customer);
        return account;
    }

    private CreditAccount openCreditAccount(Customer customer, double creditLimit) {
        CreditAccount account = new CreditAccount(customer, creditLimit);
        return account;
    }

    private boolean deposit(Account account, double amount) {
        Transaction transaction = new Transaction(
                TypeTransaction.DEPOSIT,
                amount,
                null,
                account.getAccountNumber());
        boolean result = account.deposit(amount, transaction);
        transaction.setSuccess(result);
        this.transactions.add(transaction);
        System.out.println("Текущий баланс: " + account.getBalance());
        return result;
    }

    private boolean withdraw(Account account, double amount) {
        Transaction transaction = new Transaction(
                TypeTransaction.WITHDRAW,
                amount,
                account.getAccountNumber(),
                null);
        boolean result = account.withdraw(amount, transaction);
        transaction.setSuccess(result);
        this.transactions.add(transaction);
        System.out.println("Текущий баланс: " + account.getBalance());
        return result;
    }

    private boolean transfer(Account from, Account to, double amount) {
        Transaction transaction = new Transaction(
                TypeTransaction.TRANSFER,
                amount,
                from.getAccountNumber(),
                to.getAccountNumber());
        boolean result = from.transfer(to, amount, transaction);
        transaction.setSuccess(result);
        this.transactions.add(transaction);
        System.out.println("Операция завершена!");
        return result;
    }

    private void printCustomerAccounts(Customer customer) {
        System.out.println("Счета клиента: " + customer.getFullName());
        for (Account account : this.accounts) {
            if (account.checkOwner(customer) == true) {
                account.printAccount();
            }
        }
    }

    private void printTransactions() {
        System.out.println("Все операции:");
        Transaction.printHeadReport();
        for (Transaction transaction : this.transactions) {
            transaction.printTransaction();
        }
    }

    private void printReport() {
        int debitCounter = 0;
        int creditCounter = 0;
        double sumDebitBalance = 0.0;
        double sumCreditBalance = 0.0;
        int successCounter = 0;
        int unsuccessCounter = 0;

        for (Account account : this.accounts) {
            if (account instanceof DebitAccount) {
                debitCounter++;
                sumDebitBalance += account.getBalance();
            } else if (account instanceof CreditAccount) {
                creditCounter++;
                sumCreditBalance += account.getBalance();
            }
        }

        for (Transaction transaction : this.transactions) {
            if (transaction.getSuccess() == true) {
                successCounter++;
            } else {
                unsuccessCounter++;
            }
        }
        System.out.println("Отчет:");
        System.out.println("Количество кредитных счетов: " + creditCounter);
        System.out.println("Количество дебитных счетов: " + debitCounter);
        System.out.println("Суммарный баланс кредитных счетов: " + sumCreditBalance);
        System.out.println("Суммарный баланс дебитных счетов: " + sumDebitBalance);
        System.out.println("Количество транзакций успешных/неуспешных: " + successCounter + "/" + unsuccessCounter);
        System.out.println("--------".repeat(8));
    }

    public boolean addCustomer(Scanner scanner) {
        scanner.nextLine();
        System.out.print("Введите ФИО клиента: ");
        String fullName = scanner.nextLine();
        Customer customer = createCustomer(fullName);
        if (customer == null) {
            return false;
        }
        this.customers.add(customer);
        System.out.print("Новый клиент: ");
        customer.printCustomer();
        return true;
    }

    public boolean newAccount(Scanner scanner, TypeAccounts typeAccount) {
        scanner.nextLine();
        System.out.print("Введите ID клиента: ");
        int customerId = scanner.nextInt();
        Customer customer = findCustomer(customerId);
        if (customer == null) {
            System.out.println("Не найден клиент с id=" + customerId);
            return false;
        }
        Account account = null;
        if (typeAccount == TypeAccounts.DEBIT) {
            account = openDebitAccount(customer);
        } else if (typeAccount == TypeAccounts.CREDIT) {
            System.out.print("Укажите кредитный лимит: ");
            double creditLimit = scanner.nextDouble();
            account = openCreditAccount(customer, creditLimit);
        } else {
            return false;
        }
        if (account == null) {
            return false;
        }
        this.accounts.add(account);
        account.printAccount();
        return true;
    }

    public boolean accountMovement(Scanner scanner, TypeProcessing typeProcessing) {
        scanner.nextLine();
        System.out.print("Введите номер счета: ");
        String accountNumber = scanner.nextLine();
        Account account = findAccount(accountNumber);
        if (account == null) {
            System.out.println("Счет " + accountNumber + " не найден!!!!");
            return false;
        }
        if (typeProcessing == TypeProcessing.DEPOSIT) {
            System.out.print("Введите сумму пополнения: ");
            double amount = scanner.nextDouble();
            return deposit(account, amount);
        } else if (typeProcessing == TypeProcessing.WITHDRAW) {
            System.out.print("Введите сумму списания: ");
            double amount = scanner.nextDouble();
            return withdraw(account, amount);
        }
        return true;
    }

    public boolean transferPrcessing(Scanner scanner) {
        scanner.nextLine();
        System.out.print("Введите номер счета (откуда): ");
        String accountFromNumber = scanner.nextLine();
        Account accountFrom = findAccount(accountFromNumber);
        if (accountFrom == null) {
            System.out.println("Счет " + accountFromNumber + " не найден!!!!");
            return false;
        }
        System.out.print("Введите номер счета (куда): ");
        String accountToNumber = scanner.nextLine();
        Account accountTo = findAccount(accountToNumber);
        if (accountTo == null) {
            System.out.println("Счет " + accountToNumber + " не найден!!!!");
            return false;
        }
        System.out.print("Введите сумму перевода: ");
        double amount = scanner.nextDouble();
        return transfer(accountFrom, accountTo, amount);
    }

    public boolean reportCustomerAccounts(Scanner scanner) {
        scanner.nextLine();
        System.out.print("Введите ID клиента: ");
        int customerId = scanner.nextInt();
        Customer customer = findCustomer(customerId);
        if (customer == null) {
            System.out.println("Не найден клиент с id=" + customerId);
            return false;
        }
        printCustomerAccounts(customer);
        return true;
    }

    public boolean reportTransaction(Scanner scanner) {
        printTransactions();
        return true;
    }

    public boolean report() {
        printReport();
        return true;
    }
}
