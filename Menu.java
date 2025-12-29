import java.util.Scanner;

public class Menu {
    private Bank bank = new Bank();
    private String[] options = {
            "Создать клиента",
            "Открыть дебетовый счет",
            "Открыть кредитный счет",
            "Пополнить",
            "Снять",
            "Перевести",
            "Показать счета",
            "Показать транзакции",
            "Отчет банка",
            "Выход"
    };

    public void printOptions() {
        System.out.println("Доступные операции:");
        for (int i = 0; i < this.options.length; i++) {
            System.out.println(i + 1 + ": " + this.options[i]);
        }
        System.out.print("Для выбора операции введите соответствующее число:");
    }

    public boolean acceptUserChoice(int userChoice, Scanner scanner) {
        boolean result = false;
        switch (userChoice) {
            case 1:
                result = bank.addCustomer(scanner);
                break;
            case 2:
                result = bank.newAccount(scanner, TypeAccounts.DEBIT);
                break;
            case 3:
                result = bank.newAccount(scanner, TypeAccounts.CREDIT);
                break;
            case 4:
                result = bank.accountMovement(scanner, TypeProcessing.DEPOSIT);
                break;
            case 5:
                result = bank.accountMovement(scanner, TypeProcessing.WITHDRAW);
                break;
            case 6:
                result = bank.transferPrcessing(scanner);
                break;
            case 7:
                result = bank.reportCustomerAccounts(scanner);
                break;
            case 8:
                result = bank.reportTransaction(scanner);
                break;
            case 9:
                result = bank.report();
                break;
            case 10:
                return false;
            default:
                System.out.println("Неизвестая команда, попробуйте команды из меню");
                result = true;
        }
        if (result == false) {
            System.out.println("Ошибка выполнения операции");
        }
        return true;
    }
}
