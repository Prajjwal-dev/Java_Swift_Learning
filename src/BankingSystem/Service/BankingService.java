package BankingSystem.Service;

import BankingSystem.Model.Account;
import BankingSystem.Model.AccountType;

import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

public class BankingService {
    ArrayList<Account> accounts = new ArrayList<>();

    //static not used because we are calling it in main by creating object
    private long nextAccountNumber = 1000000001L;

    //generating 10-digit account number through this function
    public String generateAccountNumber() {
        return String.valueOf(nextAccountNumber++);
    }

    private final Scanner sc = new Scanner(System.in);

    //Helper Function: Find account by Number
    public Account findAccountByNumber(String accNo) {
        for (Account account: accounts) {
            if (account.getAccountNumber().equals(accNo)) {
                return account;
            }
        }

        return null;
    }

    //1. Create Account Number
    public void createAccount() {
        System.out.println("--Create Account--");
        System.out.println("Enter your name: ");
        String name = sc.nextLine();

        System.out.println("Enter your email: ");
        String email = sc.nextLine();

        if(!email.endsWith("@gmail.com")) {
            System.out.println("Incorrect Email Format!");
            return;
        }

        System.out.println("Enter your account type(SAVINGS/CURRENT/FIXED_DEPOSIT): ");

        AccountType accountType;
        //using try catch exception for edge case handling and wrong input validation
        try {
            accountType = AccountType.valueOf(sc.nextLine().trim().toUpperCase());
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid account type!");
            return;
        }

        String accountNo = generateAccountNumber();
        //Balance is initially 0 so we put 0 for balance
        Account account = new Account(accountNo, name, email, accountType, 0L);

        accounts.add(account);
        System.out.println("Bank Account Created Successfully!");
        System.out.println("Your Account no is: " + accountNo);
    }

    //2. Viewing all accounts
    public void viewAllAccounts() {
        //check if account is empty
        if(accounts.isEmpty()) {
            System.out.println("No Accounts Found!");
            return;
        }

        System.out.println("Account Details: ");
        for(Account account: accounts) {
            System.out.println(account);
        }
    }

    //3. Search Account through accountNo
    public void searchAccount() {
        //check if account is empty
        if(accounts.isEmpty()) {
            System.out.println("No Accounts Found!");
            return;
        }

        System.out.println("Enter your account number: ");
        String accountNo = sc.nextLine();
        for(Account account: accounts) {
            if(account.getAccountNumber().equals(accountNo)) {
                System.out.println("Account Found!");
                System.out.println("Account Details: ");
                System.out.println(account);
                return;
            }
        }

        System.out.println("Account Not found!");
    }

    //4. Update Account
    public void updateAccount() {
        //check if account is empty
        if(accounts.isEmpty()) {
            System.out.println("No Accounts Found!");
            return;
        }

        System.out.println("Enter your account number: ");
        String accountNo = sc.nextLine();

        Account account = findAccountByNumber(accountNo);

        if(account == null) {
            System.out.println("Account not found!!");
            return;
        }

        int cho;
        do {
            System.out.println("1. Name");
            System.out.println("2. Account Type");
            System.out.println("3. Email");
            System.out.println("4. Exit Update");
            System.out.println("Enter your choice: ");
            cho = sc.nextInt();
            sc.nextLine();

            switch (cho) {
                case 1:
                    System.out.println("Enter your new name: ");
                    String name = sc.nextLine();
                    account.setName(name);
                    System.out.println("Details updated!");
                    break;

                case 2:
                    System.out.println("Enter your account type(SAVINGS/CURRENT/FIXED_DEPOSIT): ");

                    AccountType accountType;
                    //using try catch exception for edge case handling and wrong input validation
                    try {
                        accountType = AccountType.valueOf(sc.nextLine().trim().toUpperCase());
                        account.setAccountType(accountType);
                    } catch (IllegalArgumentException e) {
                        System.out.println("Invalid account type!");
                        return;
                    }
                    System.out.println("Details updated!");
                    break;

                case 3:
                    System.out.println("Enter your new email: ");
                    String email = sc.nextLine();
                    if(!email.endsWith("@gmail.com")) {
                        System.out.println("Incorrect Email Format!");
                        return;
                    }
                    account.setEmail(email);
                    System.out.println("Details updated!");
                    break;

                case 4:
                    //exiting the update operation
                    break;

                default:
                    System.out.println("Wrong input!");
            }
        } while(cho != 4);
    }

    //5. Remove Account
    public void removeAccount() {
        //Check if accounts is empty
        if(accounts.isEmpty()) {
            System.out.println("No Accounts Found!");
            return;
        }

        System.out.println("Enter your account Number");
        String accountNo = sc.nextLine();
        //removing the account if found
        boolean removed = accounts.removeIf(account-> account.getAccountNumber().equals(accountNo));
        if(removed) {
            System.out.println("Account no: " + accountNo + " is removed!");
        } else {
            System.out.println("Account Not Found!");
        }
    }

    //6. Deposit Money
    public void depositMoney() {
        //check if accounts is empty
        if(accounts.isEmpty()) {
            System.out.println("No Accounts to deposit!");
            return;
        }

        System.out.println("Enter your account number: ");
        String accNo = sc.nextLine();
        for(Account account: accounts) {
            //Search Account
            if(account.getAccountNumber().equals(accNo)) {
                System.out.println("Enter amount to deposit: ");
                long amount;
                try {
                    amount = sc.nextLong();
                } catch (InputMismatchException e) {
                    System.out.println("Input should be numeric value!");
                    return;
                }

                //check for negative or zero deposited amount
                if(amount <= 0) {
                    System.out.println("The deposited amount should be more than Rs 0");
                    return;
                }
                long newBalance = account.getBalance() + amount;
                //Balance Overflow Case when it exceeds infinity
                if(!Double.isFinite(newBalance)) {
                    System.out.println("Transaction Rejected: Balance Overflow");
                    return;
                }
                account.setBalance(newBalance);
                System.out.println("Your money is deposited!");
                System.out.println("Your Current Balance is: " + account.getBalance());
                return;
            }
        }

        System.out.println("Account not found!");
    }

    //7. Withdraw Money
    public void withdrawMoney() {
        //check if accounts is empty
        if(accounts.isEmpty()) {
            System.out.println("No Accounts to withdraw!");
            return;
        }

        System.out.println("Enter your account number: ");
        String accNo = sc.nextLine();

        for(Account account: accounts) {
            //Search Account
            if(account.getAccountNumber().equals(accNo)) {
                System.out.println("Enter amount to withdraw: ");
                long amount;
                try {
                    amount = sc.nextLong();
                } catch (InputMismatchException e) {
                    System.out.println("Input should be numeric value!");
                    return;
                }
                //check for negative or zero withdraw amount and balance
                if(amount <= 0) {
                    System.out.println("The withdraw amount should be more than Rs 0");
                    return;
                } else if (account.getBalance() < amount) {
                    System.out.println("Balance Insufficient!");
                    return;
                }
                long newBalance = account.getBalance() - amount;
                account.setBalance(newBalance);
                System.out.println("Your Account has withdrawn Rs " + amount);
                System.out.println("Your Current Balance is Rs " + account.getBalance());
                return;
            }
        }
        System.out.println("Account not found!");
    }

    //8. Check Balance
    public void checkBalance() {
        //check if accounts is empty
        if(accounts.isEmpty()) {
            System.out.println("No Accounts to withdraw!");
            return;
        }

        System.out.println("Enter your account number: ");
        String accNo = sc.nextLine();

        for(Account account: accounts) {
            if (account.getAccountNumber().equals(accNo)) {
                System.out.println("Account No: " + accNo);
                System.out.println("Your current balance is Rs" + account.getBalance());

                if(account.getBalance() < 500) {
                    System.out.println("Your Account Balance is Very Low! Please Add at least Rs 500 deposit amount in your balance!");
                }

                return;
            }
        }

        System.out.println("Account not found!");
    }

    //9. Transfer Money
    public void transferMoney() {
        //check if accounts is empty
        if(accounts.isEmpty()) {
            System.out.println("No Accounts to withdraw!");
            return;
        }

        System.out.println("Enter Sender Account no: ");
        long senderAccountNumber = sc.nextLong();

        System.out.println("Enter Receiver Account no: ");
        long receiverAccountNumber = sc.nextLong();

        //check if sender and receiver exist
        Account sender = findAccountByNumber(String.valueOf(senderAccountNumber));
        Account receiver = findAccountByNumber(String.valueOf(receiverAccountNumber));

        if(sender == null) {
            System.out.println("Sender not found!");
            return;
        }

        if(receiver == null) {
            System.out.println("Receiver not found!");
            return;
        }

        if(sender == receiver) {
            System.out.println("Sender and Receiver are same!");
            return;
        }

        System.out.println("Enter amount to transfer: ");
        long amount;
        try {
            amount = sc.nextLong();
        } catch (InputMismatchException e) {
            System.out.println("Input should be numeric value!");
            return;
        }

        //check for negative or zero transfer amount and balance
        if(amount <= 0) {
            System.out.println("The transfer amount should be more than Rs 0");
            return;
        } else if (sender.getBalance() < amount) {
            System.out.println("Balance Insufficient in sender!");
            return;
        }

        long newBalanceSender = sender.getBalance() - amount;
        long newBalanceReceiver = receiver.getBalance() + amount;
        if(!Double.isFinite(newBalanceReceiver)) {
            System.out.println("Transaction Rejected: Balance Overflow in Receiver");
            return;
        }

        sender.setBalance(newBalanceSender);
        receiver.setBalance(newBalanceReceiver);

        System.out.println(sender.getName() + " has transferred Rs " + amount + " to " + receiver.getName());
        System.out.println("Your current(sender) balance is Rs " + sender.getBalance());
    }
}
