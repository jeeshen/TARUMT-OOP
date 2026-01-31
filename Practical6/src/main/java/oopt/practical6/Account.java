
package oopt.practical6;
import java.util.Date;

public class Account {
    private String accountNo;
    private double balance;
    private Date dateCreated;
    
    public Account(String accountNo,double balance, Date dateCreated) {
        this.accountNo = accountNo;
        this.balance = balance;
        this.dateCreated = dateCreated;
    }
    
    public void setAccountNo(String accountNo) {
        this.accountNo = accountNo;
    }
    
    public void setBalance(double balance) {
        this.balance = balance;
    }
    
    public void setDateCreated(Date dateCreated) {
        this.dateCreated = dateCreated;
    }
    
    public String getAccountNo() {
        return this.accountNo;
    }
    
    public double getBalance() {
        return this.balance;
    }
    
    public Date getDateCreated() {
        return this.dateCreated;
    }
    public void deposit(double cashIn) {
        this.balance += cashIn;
    }
    
    public boolean withdrawal (double cashOut) {
        if (cashOut <= this.balance) {
            this.balance -= cashOut;
            return true;
        }
        else {
            return false;
        }
    }
}
