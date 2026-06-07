import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args){ 
        Scanner sc = new Scanner(System.in);
        AccountManager managers = new AccountManager();

        int choice;
        while(true){
            System.out.println("\n==== Bank Account Management ====");
            System.out.println("1. Create Account");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Check Balance");
            System.out.println("5. Transfer Funds");
            System.out.println("6. Transaction History");
            System.out.println("7. View Account Details");
            System.out.println("8. View All Accounts");
            System.out.println("9. Exit");

            try{
                System.out.print("Enter choice: ");
                choice = sc.nextInt();

                switch(choice){
                    case 1 -> {
                        sc.nextLine();

                        System.out.print("Enter Account Holder Name: ");
                        String name = sc.nextLine();
                        System.out.print("Enter initial Balance amount: ");
                        double initialBalance = sc.nextDouble();
                        managers.createAccount(name, initialBalance);
                    }

                    case 2 -> {
                        System.out.print("Enter account number: ");
                        int depositAcc = sc.nextInt();
                        System.out.print("Enter deposit amount: ");
                        double depositAmount = sc.nextDouble();
                        managers.deposit(depositAcc, depositAmount);
                    }

                    case 3 -> {
                        System.out.print("Enter account number: ");
                        int withdrawAcc = sc.nextInt();
                        System.out.print("Enter deposit amount: ");
                        double withdrawAmount = sc.nextDouble();
                        managers.withdraw(withdrawAcc, withdrawAmount);
                    }

                    case 4 -> {
                        System.out.print("Enter account number: ");
                        int balanceAcc = sc.nextInt();
                        managers.checkBalance(balanceAcc);
                    }

                    case 5 -> {
                        System.out.print("Enter sender account number: ");
                        int senderAccNo = sc.nextInt();
                        System.out.print("Enter receiver account number: ");
                        int receiverAccNo = sc.nextInt();
                        System.out.print("Enter transfer amount: ");
                        double amount = sc.nextDouble();
                        managers.transferFunds(senderAccNo, receiverAccNo, amount);
                    }

                    case 6 -> {
                        System.out.print("Enter account number: ");
                        int transactionAcc = sc.nextInt();
                        managers.viewTransactionHistory(transactionAcc);
                    }

                    case 7 -> {
                        System.out.print("Enter account number: ");
                        int viewAcc = sc.nextInt();
                        managers.viewAccountDetails(viewAcc);
                    }

                    case 8 -> managers.displayAccount();
                    case 9 -> {
                        System.out.println("GoodBye! Exiting....");
                        return;
                    }
                    default -> System.out.println("Invalid choice, Try again.");
                }
            }catch(InputMismatchException e){
                System.out.println("Input mismatch Error, Please enter only number");
                sc.nextLine();
            }
        }
    }
}