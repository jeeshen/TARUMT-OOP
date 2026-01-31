package P6Q2;
//subclass

import java.util.Date;

public class SavingAccount extends Account{
    //properties
    private static double interestRate = 0.15;
    
    //constructor
    public SavingAccount(String accountNo, double balance, Date dateCreated){
        super(accountNo, balance, dateCreated);
    }
    
    //getter
    public static double getInterestRate(){
        return SavingAccount.interestRate;
    }
    
    //setter
    public static void setInterestRate(double interestRate){
        SavingAccount.interestRate = interestRate;
    }
    
    public double calcInterest(){
        return super.getBalance() * SavingAccount.interestRate / 12;
    }
    
    public void addInterest(){
        double interest = calcInterest();
        super.deposit(interest);
    }
}