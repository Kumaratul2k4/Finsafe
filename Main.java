import java.util.Scanner;

public class Main {
    public static void main(String args[]){
        Scanner sc = new Scanner (System.in);

        // Create account
        System.out.print ("Enter Account Holder name: ");
        String name = sc.nextLine();
        System.out.print ("Enter Initial balnace: ");
        double initialBalance = sc.nextDouble();

        Account account = new Account (name,initialBalance);
        int choice;
        do{
            System.out.println ("\n -----FineSafe Wallet-----");
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. View Mini Statement");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            try{
                switch(choice){
                    case 1:
                        System.out.println("Enter Deposit amount:");
                        double depositAmount = sc.nextDouble();
                        account.deposit(depositAmount);
                        break;
                    case 2:
                        System.out.println("Enter Withdraw amount:");
                        double withdrawAmount = sc.nextDouble();
                        account.processTransaction(withdrawAmount);
                        break;
                    case 3:
                        account.printMiniStatement();
                        break;
                    case 4:
                        System.out.println("Thankyou for using Finsafe.");
                        break;
                    default:
                        System.out.println("Invalid choice.");
                        break;
                }
            } 
            catch (IllegalArgumentException e){
                System.out.println("Error: " + e.getMessage());
            }
            catch (InsufficientFundsException e){
                System.out.println("Error: " + e.getMessage());
            }
        } while (choice != 4);
        sc.close();

    }    
}
