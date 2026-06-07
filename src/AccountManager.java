import java.util.ArrayList;

public class AccountManager {
    private final ArrayList<Account> accounts = new ArrayList<>();

    // Account Creation
    public void createAccount(String name, double initialBalance){
        Account account = new Account(name, initialBalance);
        accounts.add(account);

        System.out.println("\nAccount created successfully.");
        System.out.println("Account number: " +account.getAccountNumber());
    }

    // Search Account
    public Account findAccount(int accountNumber){
        for(Account account : accounts){
            if(account.getAccountNumber() == accountNumber){
                return account;
            }
        }
        return null;
    }

    // Deposit Amount
    public void deposit(int accountNumber, double amount){
        Account account = findAccount(accountNumber);

        if(account != null){
            account.deposit(amount);
            System.out.println(amount+" deposited successfully.");
            System.out.println("Current Balance: " + account.getBalance());
        }
        else System.out.println("Account not found.");
    }

    // Withdrawl Amount
    public void withdraw(int accountNumber, double amount){
        Account account = findAccount(accountNumber);

        if(account != null){
            account.withdraw(amount);
            System.out.println(amount+" withdrawl successfully.");
            System.out.println("Remaining Balance: " + account.getBalance());
        }
        else System.out.println("Account not found.");
    }

    // Check Balance
    public void checkBalance(int accountNumber){
        Account account = findAccount(accountNumber);

        if(account != null){
            System.out.println("Account Number: "+account);
            System.out.println("Your account Balance: " +account.getBalance());
        }
        else System.out.println("Account not found.");
    }

    // View Account Details by Account Number
    public void viewAccountDetails(int accountNumber){
        Account account = findAccount(accountNumber);

        if(account != null){
            System.out.println("-----------------------------");
            System.out.println("-------Account Details-------");
            account.displayAccount();
            System.out.println("-----------------------------");
        }
        else System.out.println("Account not found.");
    }

    // Transfer Funds
    public void transferFunds(int senderAccNo, int receiverAccNo, double amount){
        Account sender = findAccount(senderAccNo);
        Account receiver = findAccount(receiverAccNo);

        if(sender == null){
            System.out.println("Sender Account not found.");
            return;
        }

        if(receiver == null){
            System.out.println("Receiver Account not found.");
            return;
        }

        if(amount <= 0){
            System.out.println("Invalid amount.");
            return;
        }

        if(sender.getBalance() < amount){
            System.out.println("Insufficient Balance.");
            return;
        }

        sender.withdraw(amount);
        receiver.deposit(amount);

        sender.getTransactions().add(new Transaction("Transfer to " + receiverAccNo, amount));
        receiver.getTransactions().add(new Transaction("Received from " + senderAccNo, amount));
        
        System.out.println("Transfer successfully.");
    }

    // View Transaction History by Account Number
    public void viewTransactionHistory(int accountNumber){
        Account account = findAccount(accountNumber);

        if(account == null){
            System.out.println("Account not found.");
            return;
        }

        System.out.println("\n===== Transaction History =====");

        if(account.getTransactions().isEmpty()){
            System.out.println("No transactions found.");
            return;
        }

        for(Transaction t : account.getTransactions())
            System.out.println(t);
    }

    // Display all Accounts
    public void displayAccount(){
        if(accounts.isEmpty()){
            System.out.println("Bank does not has any accounts.");
            return;
        }
        System.out.println("====== Display All Accounts ======");
        for(Account account : accounts){
            System.out.println("-----------------------------");
            account.displayAccount();
            System.out.println("-----------------------------");
        }
    }
}