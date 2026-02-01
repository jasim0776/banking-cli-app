
import java.util.Scanner;
import service.BankingService;

public class BankingApp {

    public static void main(String[] args) {

        // Scanner is used to read user input from the console
        Scanner scanner = new Scanner(System.in);

        // BankingService contains the main application logic
        BankingService bankingService = new BankingService(scanner);

        // Start the banking application
        bankingService.start();
    }
}
