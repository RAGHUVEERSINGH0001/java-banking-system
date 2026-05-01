import entity.Account;
import service.BankingService;
import service.TransactionService;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        List<Account> accounts = new ArrayList<>();

        // SAME ACCOUNT LIST SHARED
        BankingService bankingService =
                new BankingService(accounts);

        TransactionService transactionService =
                new TransactionService(accounts);

        while (true) {

            System.out.println("\n===== BANK MENU =====");
            System.out.println("1. Create Account");
            System.out.println("2. Check Balance");
            System.out.println("3. Deposit");
            System.out.println("4. Withdraw");
            System.out.println("5. Transfer");
            System.out.println("6. Exit");

            System.out.print("Enter choice: ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    bankingService.CreateAcn();
                    break;

                case 2:
                    bankingService.checkbal();
                    break;

                case 3:
                    transactionService.deposit();
                    break;

                case 4:
                    transactionService.withdraw();
                    break;

                case 5:
                    transactionService.transfer();
                    break;

                case 6:
                    System.out.println(
                            "Thank you for using Banking System!");
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}