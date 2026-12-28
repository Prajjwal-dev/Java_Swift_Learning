package BankingSystem;

import BankingSystem.Service.BankingService;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        //Creating service object
        BankingService bankingService = new BankingService();
        int ch;

        do {
            System.out.println("--Banking System--");
            System.out.println("1. Create Account");
            System.out.println("2. View All Accounts");
            System.out.println("3. Search Account");
            System.out.println("4. Update Account");
            System.out.println("5. Remove Account");
            System.out.println("6. Deposit Money");
            System.out.println("7. Withdraw Money");
            System.out.println("8. Check Balance");
            System.out.println("9. Transfer Money");
            System.out.println("10. Exit");
            System.out.println("Enter your choice: ");
            Scanner sc = new Scanner(System.in);
            ch = sc.nextInt();
            System.out.println();

            //MVP are case 1-5 then other 6-9 are bank functional requirement
            switch (ch) {
                case 1:
                    //Create student
                    bankingService.createAccount();
                    break;

                case 2:
                    //view all accounts
                    bankingService.viewAllAccounts();
                    break;

                case 3:
                    //Search Bank Account using accountNumber
                    bankingService.searchAccount();
                    break;

                case 4:
                    //Update bank account
                    bankingService.updateAccount();
                    break;

                case 5:
                    //Remove Bank Account
                    bankingService.removeAccount();
                    break;

                case 6:
                    //Deposit Money
                    bankingService.depositMoney();
                    break;

                case 7:
                    //Withdraw Money
                    bankingService.withdrawMoney();
                    break;

                case 8:
                    //Check Balance
                    bankingService.checkBalance();
                    break;

                case 9:
                    //Exiting
                    bankingService.transferMoney();
                    break;

                case 10:
                    //Exiting
                    System.out.println("Exiting....");
                    break;

                default:
                    System.out.println("Wrong input!");
            }
        }while (ch != 10);
    }
}
