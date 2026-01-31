/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package oopt.practical1;

import java.util.Scanner;

public class P1Q3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter your credit card number: ");
        int cardNumber = sc.nextInt();
        sc.nextLine();
        
        int sum1 = 0;
        int temp1 = cardNumber;
        for(int i = 0; i < 8; i+=2) {
            sum1 += temp1 % 10;
            temp1 /= 100;
        }
        
        int sum2 = 0;
        int temp2 = cardNumber / 10;
        for (int i = 1; i < 8 ; i +=2) {
            int digit = temp2 % 10;
            if (digit/10 != 0)
                sum2 += digit/10;
            sum2 += digit % 10;
            temp2 /= 100;
        }
        
        int sum3 = sum1 + sum2;
        if (sum3 % 10 == 0) 
            System.out.println("The card number is valid");
        else {
            System.out.println("The card number is invalid");
            System.out.println("The last digit should be " + ((cardNumber - sum3 + 10) % 10));
        }
    }
}
