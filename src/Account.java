import java.util.ArrayList;

class Account{
    private static int nextAccountNumber = 1001;

    private final int accountNumber;
    private final String accountName;
    private double balance;

    private final ArrayList<Transaction> transactions = new ArrayList<>();

    // Constructor
    public Account(String accountName, double balance){
        this.accountNumber = nextAccountNumber++;
        this.accountName = accountName;
        this.balance = balance;
    }

    // Withdraw
    public void withdraw(double amount){
        if(balance >= amount){
            balance-=amount;
            transactions.add(new Transaction("Withdrawl", amount));
        }
        else System.out.println("Insufficient Balance.");
    }

    // Deposit
    public void deposit(double amount){
        balance += amount;
        transactions.add(new Transaction("Deposit", amount));
    }

    // Display Account Details
    public void displayAccount(){
        System.out.println("Account number: " +accountNumber);
        System.out.println("Account Holder Name: " +accountName);
        System.out.println("Balance : " +balance);
    }

    // Transaction History
    public ArrayList<Transaction> getTransactions(){
        return transactions;
    }

    // Getters
    public int getAccountNumber(){
        return accountNumber;
    }

    public String getAccountName(){
        return accountName;
    }

    public double getBalance(){
        return balance;
    }
}