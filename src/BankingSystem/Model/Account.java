package BankingSystem.Model;

public class Account {
    //Instance member
    private String accountNumber;
    private String name;
    private long balance;
    private AccountType accountType;
    private String email;

    //Constructor
    public Account(String accNo, String name, String email, AccountType accountType, long balance) {
            this.accountNumber = accNo;
            this.name = name;
            this.balance = balance;
            this.accountType = accountType;
            this.email = email;
    }

    //Getter
    public String getAccountNumber() {
        return accountNumber;
    }

    public String getName() {
        return name;
    }

    public long getBalance() {
        return balance;
    }

    public AccountType getAccountType() {
        return accountType;
    }

    public String getEmail() {
        return email;
    }

    //Setter
    public void setName(String name) {
        this.name = name;
    }

    public void setBalance(long balance) {
        this.balance = balance;
    }

    public void setAccountType(AccountType accountType) {
        this.accountType = accountType;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    //overriding toString function for prettier display
    @Override
    public String toString() {
        return "Account Number: " + accountNumber
                + "\nName: " + name
                + "\nAccount Type: " + accountType
                + "\nEmail: " + email
                + "\nBalance: Rs " + balance;
    }
}
