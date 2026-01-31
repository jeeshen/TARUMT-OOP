
package oopt.practical6;
import java.util.Date;

public class CurrentAccount extends Account {
    public static int freeTransaction = 3;
    public static double transactionFee = 3.00;
    
    private int transactionCount;
    
    public CurrentAccount (String accountNo, double balance, Date dateCreated) {
        super(accountNo,balance,dateCreated);
        this.transactionCount = 0;
    }
    
    public static double getFreeTransaction() {
       return CurrentAccount.freeTransaction;
    }
    
    public static double getTransactionFee() {
        return CurrentAccount.transactionFee;
    }
    public int getTransactionCount() {
        return this.transactionCount;
    }
    
    public static void setFreeTransaction(int freeTransaction) {
        CurrentAccount.freeTransaction = freeTransaction;
    }
    
    public static void setTransactionFee (double transactionFee) {
        CurrentAccount.transactionFee = transactionFee;
    }
    
    public void setTransactionCount(int transactionCount) {
        this.transactionCount = transactionCount;
    }
    
    public void increaseTransactionCount() {
        this.transactionCount++;
    }
    
    public boolean deductTransactionFees() {
        return withdrawal(transactionFee);
    }
}
