
package oopt.practical6;

import java.util.Date;
import java.util.Calendar;
import java.util.Scanner;

public class P6Q1 {
    
    public static void testDeposit(Account acc) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Deposit:");
        System.out.println("Current balance ((before deposit):"+acc.getBalance());
        System.out.print("Enter deposit value: ");
        acc.deposit(sc.nextDouble());
        System.out.println("Current balance (after deposit):" + acc.getBalance());
    }
    
    public static void testWithdrawal(Account acc) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Withdrawal:");
        System.out.println("Current balance ((before withdrawal):"+acc.getBalance());
        System.out.print("Enter withdrawal value: ");
        boolean success = acc.withdrawal(sc.nextDouble());
        while(!success) {
            System.out.print("Insufficient amoumt. Please reenter: ");
            success = acc.withdrawal(sc.nextDouble());
        }
        System.out.println("Current balance (after withdrawal):" + acc.getBalance());
    }
        
    public static void testCalcInterest(Account acc) {
        if( acc instanceof SavingAccount) {
            Calendar c = Calendar.getInstance();
            c.set(2024,8,31);
            Date testDate1 = c.getTime();
            c.set(2024,9,1);
            Date testDate2 = c.getTime();
            Date[] testDates = {testDate1, testDate2};
            for(Date date:testDates) {
                c.setTime(date);
                int lastDayOfMonth = c.getActualMaximum(Calendar.DAY_OF_MONTH);
                int currentDay = c.get(Calendar.DAY_OF_MONTH);
                if (lastDayOfMonth == currentDay) {
                    System.out.println("Current Balance: "+acc.getBalance());
                    System.out.println("Interest Amount: "+((SavingAccount)acc).calcInterest());
                    ((SavingAccount)acc).addInterest();
                    System.out.println("Balance(after adding interest): "+acc.getBalance());
                }
            }
            
        }
    }
    
    public static void main(String[] args) {
        Calendar c = Calendar.getInstance();
        c.set(2024,8,20);
        Date date1 = c.getTime();
        c.set(2024,8,30);
        Date date2 = c.getTime();
        
        Account[] accArr = {
            new  CurrentAccount("12345678",3000.00,date1),
            new SavingAccount("9876543210",2500.00,date2)
        };
        
        for( Account acc: accArr) {
            testDeposit(acc);
            testWithdrawal(acc);
        }
    }
}
