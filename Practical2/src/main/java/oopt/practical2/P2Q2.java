/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package oopt.practical2;
import java.util.Scanner;

public class P2Q2 {
    public static double sqrt(int x) {
        double lowerLimit = 0, upperLimit = 0;
        double midpoint, squareMidpoint;
        
        if (x < 0) {
            System.out.println("No negative value accepted.");
            System.exit(1);
        }
        else if (x == 0) {
            return 0;
        }
        else if (x < 1.0) {
            lowerLimit = x;
            upperLimit = 1.0;
        }
        else if (x > 1.0) {
            lowerLimit = 1.0;
            upperLimit = x;
        }
        
        while (Math.abs((lowerLimit - upperLimit)/lowerLimit) >= 1.0e-8) {
            midpoint = (lowerLimit + upperLimit) / 2;
            squareMidpoint = midpoint * midpoint;
            if (squareMidpoint > x )
                upperLimit = midpoint;
            else
                lowerLimit = midpoint;
        }
        return (lowerLimit + upperLimit) / 2;
    }
    public static void main (String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter number: ");
        int x = sc.nextInt();
        sc.nextLine();
        
        System.out.printf("The squareroot of %d is %.2f",x, (double)sqrt(x));
    }
}
