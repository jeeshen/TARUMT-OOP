/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package oopt.practical2;
import java.util.Scanner;

public class P2Q4 {
    public static int calculateAverage (int num1, int num2) {
        return (num1 + num2) / 2;
    }
    public static int calculateAverage (int num1, int num2, int num3) {
        return (num1 + num2 + num3) / 3;
    }
    public static double calculateAverage (double num1, double num2) {
        return (num1 + num2) / 2;
    }
    public static double calculateAverage (double num1, double num2, double num3) {
        return (num1 + num2 + num3) / 3;
    }
    public static void main (String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Enter 3 numbers:");
        System.out.print("Enter first number: ");
        int num1 = sc.nextInt();
        sc.nextLine();
        
        System.out.print("Enter second number: ");
        int num2 = sc.nextInt();
        sc.nextLine();
        
        System.out.print("Enter third number: ");
        int num3 = sc.nextInt();
        sc.nextLine();
        
        if (num3 != 0) 
            System.out.printf("Average of %d, %d and %d: %.2f\n", num1, num2, num3, (double)calculateAverage(num1, num2, num3));
        else
            System.out.printf("Average of %d and %d: %.2f\n", num1, num2, (double)calculateAverage(num1, num2));
    }
}
