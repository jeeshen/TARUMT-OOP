package P6Q2;
import java.util.Date;
import java.util.Objects;

//P6Q1
public class Account {
    //properties
    private String accountNo;
    private double balance;
    private Date dateCreated;
    
    //constructor
    public Account(String accountNo, double balance, Date dateCreated){
        this.accountNo = accountNo;
        this.balance = balance;
        this.dateCreated = dateCreated;
    }
    
    //setter
    public void setAccountNo(String accountNo){
        this.accountNo = accountNo;
    }
    
    public void setBalance(double balance){
        this.balance = balance;
    }
    
    public void setDateCreated(Date dateCreated){
        this.dateCreated = dateCreated;
    }
    
    //getter
    public String getAccountNo(){
        return this.accountNo;
    }
    
    public double getBalance(){
        return this.balance;
    }
    
    public Date getDateCreated(){
        return this.dateCreated;
    }
    
    public void deposit(double cashIn){
        this.balance += cashIn;
    }
    
    public boolean withdrawal(double cashOut){
        if(cashOut <= this.balance){
            this.balance -= cashOut;
            return true;
        }else
            return false;
    }
    
    public String toString(){ //q2b
        return "Account no: " + accountNo + 
                "\nBalance: " + balance + 
                "\nDate created: " + dateCreated;
    }

    @Override
    public boolean equals(Object obj) {
       if(obj instanceof Account){
           if(((Account)obj).accountNo == this.getAccountNo())
               return true;
       }
       return false;
    }
    
   
   
}