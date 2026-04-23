// Logic + Encapsulation
import java.util.ArrayList;

public class Account {
    // Encapsulation
    private String accountHolder;
    private double balance;
    private ArrayList<Double> transactionHistory;

    // Consructor
    public Account(String accountHolder,double intitialbalance){
        this.accountHolder = accountHolder;
        this.balance = intitialbalance;
        this.transactionHistory = new ArrayList<>();
    }
    // Getter for balance checking 
    public double getbalance(){
        return balance;
    }

    // Deposit money method
    public void deposit (double amount){
        if (amount <= 0){
            throw new IllegalArgumentException("Deposit amount must be positive");
        }
        balance += amount;
        addTransaction(amount);
        System.out.println("Deposit Successful");
    }
    // Withdraw money method
    public void processTransaction(double amount) throws InsufficientFundsException{
        if (amount <= 0){
            throw new IllegalArgumentException("Amount must be positive");
        }
        if (amount > balance){
            throw new InsufficientFundsException("Insufficient balance");
        }
        balance -= amount;
        addTransaction(-amount);
        System.out.println("Withdrawal Successful");
    }

    // Keep only last 5 transactions
    private void addTransaction(double amount){
        if (transactionHistory.size() >= 5){
            transactionHistory.remove(0);
        }
        transactionHistory.add(amount);
    }

    // Print Mini statment
    public void printMiniStatement(){
        System.out.println("\n---Last 5 Transactions---");
        if (transactionHistory.isEmpty()){
            System.out.println("No transactions found");
        }
        for(double txn : transactionHistory){
            if (txn > 0){
                System.out.println("Deposit: " + txn);
            }
            else{
                System.out.println("Withdrawal: " + (-txn));
            }
        }
        System.out.println("Current Balance: " + balance);
    }
}


