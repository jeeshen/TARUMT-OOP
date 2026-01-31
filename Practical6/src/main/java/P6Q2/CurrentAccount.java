package P6Q2;

import java.util.Date;
import java.util.Scanner;

public class CurrentAccount extends Account{
    private static int freeTransactions = 3;
    private static double transactionFee = 3.00;
    
    private int transactionCount;
    
    //constructor
    public CurrentAccount(String accountNo, double balance, Date dateCreated){
        super(accountNo, balance, dateCreated);
        this.transactionCount = 0;
    }
    
    //getter
    public static double getFreeTransactions(){
        return CurrentAccount.freeTransactions;
    }
    
    public static double getTransactionFee(){
        return CurrentAccount.transactionFee;
    }
    
    public int getTransactionCount(){
        return this.transactionCount;
    }
    
    //setter
    public static void setFreeTransactions(double freeTransacitons){
        CurrentAccount.freeTransactions = freeTransactions;
    }
    
    public static void setTransactionFee(double transactionFee){
        CurrentAccount.transactionFee = transactionFee;
    }
    
    public void setTransactionCount(int transactionCount){
        this.transactionCount = transactionCount;
    }
    
    public void increaceTransactionCount(){
        this.transactionCount++;
    }
    
    public void deductTransactionFee(){
       super.withdrawal(transactionFee);
    }
    
    public void deposit(double cashIn){
         if(getTransactionCount() > CurrentAccount.getFreeTransactions()){
            if((cashIn + getBalance()) < CurrentAccount.getTransactionFee()){
                System.out.println("Insufficient amount to proceed the transaction.");
            }
        }
         
        super.deposit(cashIn);
        increaceTransactionCount();
        
        if(getTransactionCount() > CurrentAccount.getFreeTransactions())
            deductTransactionFee();
        System.out.println("Current balance (after deposit): " + getBalance());
    }
    
    public boolean withdrawal(double cashOut){
        if(getTransactionCount() > CurrentAccount.getFreeTransactions()){
            if((getBalance() - cashOut ) < CurrentAccount.getTransactionFee()){
                System.out.println("Insufficient amount to proceed the transaction.");
                return false;
            }
        }
        if(super.withdrawal(cashOut)){
            increaceTransactionCount();
        
            if(getTransactionCount() > CurrentAccount.getFreeTransactions())
                deductTransactionFee();
            System.out.println("Current balance (after withdrawal): " + getBalance());
            return true;
        } else {
            System.out.println("Insufficient amout to withdraw.");
            return false;
        } 
    } 
    
    
    public String toString(){ //q2b
        return super.toString() + 
                "\nFree Transactions: " + freeTransactions + 
                "\nTransaction Fee: " + transactionFee + 
                "\nTransaction Count: " + transactionCount;
                
    }
    
   
}