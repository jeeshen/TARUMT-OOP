
package oopt.practical6;
import java.util.Date;

public class SavingAccount extends Account{
    private static double interestRate = 0.15;
    
    public SavingAccount(String accountNo, double balance, Date dateCreated) {
        super(accountNo,balance,dateCreated);
    }
    
    public static double getInterestRate() {
        return SavingAccount.interestRate;
    }
    
    public static void setInterestRate(double interestRate) {
        SavingAccount.interestRate = interestRate;
    }
    
    public double calcInterest() {
        return getBalance()+SavingAccount.interestRate /12;
    }
    public void addInterest() {
        double interest = calcInterest();
        super.deposit(interest);
    }
}
