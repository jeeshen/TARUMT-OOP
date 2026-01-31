
package oopt.practical6;
import java.util.Scanner;
import java.util.Date;
public class P6Q1C {
    
    public static CurrentAccount testDeposit(Account acc){
        Scanner sc = new Scanner(System.in);
        if(((CurrentAccount)acc).getTransactionCount() >  CurrentAccount.getFreeTransaction() ){
            if(((CurrentAccount)acc).deductTransactionFees()){
                System.out.println("Deposit: ");
                System.out.println("Current Balance(before deposit): " + acc.getBalance());
                System.out.print("Enter deposit value:");
                acc.deposit(sc.nextDouble());
                System.out.println("Current Balance(after deposit): " + acc.getBalance());
                ((CurrentAccount)acc).increaseTransactionCount();
                ((CurrentAccount)acc).deductTransactionFees();
            } else
                System.out.println("Insufficient amount. Unable to proceed transaction.");
        }else{
            System.out.println("Deposit: ");
            System.out.println("Current Balance(before deposit): " + acc.getBalance());
            System.out.print("Enter deposit value:");
            acc.deposit(sc.nextDouble());
            System.out.println("Current Balance(after deposit): " + acc.getBalance());
            ((CurrentAccount)acc).increaseTransactionCount();
        }     
        return (CurrentAccount)acc;
    }
    
    public static CurrentAccount testWithdrawal(Account acc){
        Scanner sc = new Scanner(System.in);
        CurrentAccount ca  = (CurrentAccount) acc;
        if(((CurrentAccount)acc).getTransactionCount() >  CurrentAccount.getFreeTransaction() ){
            if(ca.getBalance() > CurrentAccount.getTransactionFee()){
                System.out.println("Withdrawal: ");
                System.out.println("Current Balance(before withdrawal): " + ca.getBalance());
                System.out.print("Enter withdrawal value:");
                double withdrawalAmount = sc.nextDouble();
                boolean success = (withdrawalAmount+ ca.getBalance()) > CurrentAccount.getTransactionFee();
                while(!success){
                    System.out.print("Insufficient amount.Please reenter: ");
                    success = ca.withdrawal(sc.nextDouble());
                }
                ca.deductTransactionFees();
                ca.withdrawal(withdrawalAmount);
                ca.increaseTransactionCount();
                System.out.println("Current Balance(after withdrawal): " + acc.getBalance());
            }
        }else{
            System.out.println("Withdrawal: ");
                System.out.println("Current Balance(before withdrawal): " + ca.getBalance());
                System.out.print("Enter withdrawal value:");
                double withdrawalAmount = sc.nextDouble();
                boolean success = (withdrawalAmount + ca.getBalance()) > CurrentAccount.getTransactionFee();
                while(!success){
                    System.out.print("Insufficient amount.Please reenter: ");
                    success = ca.withdrawal(sc.nextDouble());
                }
                ca.withdrawal(withdrawalAmount);
                ca.increaseTransactionCount();
                
                System.out.println("Current Balance(after withdrawal): " + acc.getBalance());
        }
        return ca;
    }
    
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        CurrentAccount ca = new CurrentAccount("987654321", 3000.00, new Date());
        System.out.println("Account no:  " + ca.getAccountNo());
        boolean end = false;
        do{
            System.out.println("\nTransaction Count: " + ca.getTransactionCount());
            System.out.println("1) Check Balance"
                            + "\n 2) Deposit"
                            + "\n 3) Withdraw"
                            + "\n 4) Exit");
            System.out.print("Select action:");
            int action = sc.nextInt();
            sc.nextLine();
            
            switch(action){
                case 1: 
                    System.out.println("\n\n");
                    System.out.println("Balance: " + ca.getBalance());
                    break;
                case 2: 
                    System.out.println("\n\n");
                    ca = testDeposit(ca);
                    break;
                case 3: 
                    System.out.println("\n\n");
                    ca = testWithdrawal(ca);
                    break;
                default:
                    end = true;
            }
        }while(end = true);
        
    }
}