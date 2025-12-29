import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Menu menu = new Menu();
        boolean requestProcessing;
        Scanner scanner = new Scanner(System.in);
        scanner.useLocale(Locale.US);
        while (true) {
            menu.printOptions();
            int userChoice = scanner.nextInt();
            requestProcessing = menu.acceptUserChoice(userChoice, scanner);
            if (requestProcessing == false) {
                break;
            }
        }
        scanner.close();
        System.out.println("До новых встреч!");
    }
}
