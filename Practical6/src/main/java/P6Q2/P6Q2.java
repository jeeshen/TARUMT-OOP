package P6Q2;

import java.util.Date;
import java.util.Scanner;

public class P6Q2 {

    public static int menu(){
        Scanner sc = new Scanner(System.in);
        System.out.println("\n 1) Check Balance"
                         + "\n 2) Deposit"
                         + "\n 3) Withdrawal"
                         + "\n 4) Exit");
        System.out.print("Select action: ");
        return sc.nextInt();
    }
    
    public static CurrentAccount makeDeposit(CurrentAccount ca){
        Scanner sc = new Scanner(System.in);
        System.out.println("Current balance: " + ca.getBalance());
        System.out.print("Enter deposit value: ");
        double deposit = sc.nextDouble();
        
        if(ca.getTransactionCount() > CurrentAccount.getFreeTransactions()){
            if((deposit + ca.getBalance()) < CurrentAccount.getTransactionFee()){
                System.out.println("Insufficient amount to proceed the transaction.");
                return ca;
            }
        }
        
        ca.deposit(deposit);
        ca.increaceTransactionCount();
        
        if(ca.getTransactionCount() > CurrentAccount.getFreeTransactions())
            ca.deductTransactionFee();
        System.out.println("Current balance (after deposit): " + ca.getBalance());
         
        return ca;
    }
    
     public static CurrentAccount makeWithdrawal(CurrentAccount ca){
        Scanner sc = new Scanner(System.in);
        System.out.println("Current balance: " + ca.getBalance());
        System.out.print("Enter withdrawal value: ");
        double withdrawal = sc.nextDouble();
        
        if(ca.getTransactionCount() > CurrentAccount.getFreeTransactions()){
            if((ca.getBalance() - withdrawal ) < CurrentAccount.getTransactionFee()){
                System.out.println("Insufficient amount to proceed the transaction.");
                return ca;
            }
        }
        if(ca.withdrawal(withdrawal)){
            ca.increaceTransactionCount();
        
            if(ca.getTransactionCount() > CurrentAccount.getFreeTransactions())
                ca.deductTransactionFee();
            System.out.println("Current balance (after withdrawal): " + ca.getBalance());
        } else {
            System.out.println("Insufficient amout to withdraw.");
        }

        return ca;
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        CurrentAccount ca = new CurrentAccount("9876543210", 2000.00, new Date());
        CurrentAccount ca2 = new CurrentAccount("0123456789", 2000.00, new Date());
        CurrentAccount ca3 = new CurrentAccount("9876543210", 1000.00, new Date());
        int action = 0;
        do{
            //q2b
            System.out.println(ca); 
            //q2c
            System.out.println(ca2);
            System.out.println(ca3);
            System.out.println(ca.getAccountNo()  + "==" + ca2.getAccountNo() + ":" + ca.equals(ca2));
            System.out.println(ca.getAccountNo()  + "==" + ca3.getAccountNo() + ":" + ca.equals(ca3));
            action = menu();
            //System.out.println("Transaction count: " + ca.getTransactionCount());
            switch(action){
                case 1: 
                    System.out.println("Current Balance(RM): " + ca.getBalance());
                    break;
                case 2:
                    System.out.println("Current balance: " + ca.getBalance());
                    System.out.print("Enter deposit value: ");
                    double deposit = sc.nextDouble();
                    ca.deposit(deposit);
                    break;
                case 3:
                    System.out.println("Current balance: " + ca.getBalance());
                    System.out.print("Enter withdrawal value: ");
                    double withdrawal = sc.nextDouble(); 
                    ca.withdrawal(withdrawal);
                    break;
                case 4: 
                    break;
                default: 
                    System.out.println("Invalid selection. Please reenter.");

            }
        }while(action != 4);
 
    }
}