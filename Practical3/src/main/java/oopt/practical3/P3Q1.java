/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package oopt.practical3;
import java.util.Scanner;

public class P3Q1 {

    public static void main(String[] args) {
        int numberQuiz;
        int sum = 0;
        int aboveAvg = 0;
        int belowAvg = 0;
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter number of quiz score to process: ");
        numberQuiz = sc.nextInt();
        sc.nextLine();
        
        int[] quiz = new int[numberQuiz];
        
        System.out.printf("\n");
        for (int i = 0; i < numberQuiz; i++) {
            System.out.printf("Score %d: ", i+1);
            quiz[i] = sc.nextInt();
            sc.nextLine();
            sum += quiz[i];
        }
        double avg = (double)sum / numberQuiz;
        
        System.out.printf("\nResults\n=======\n");
        System.out.printf("Average is %.2f\n", avg);
        
        for(int i:quiz) {
            if (i >= avg)
                aboveAvg++;
            else
                belowAvg++;
        }
        System.out.printf("Number of scores above or equal to the average is %d\n", aboveAvg);
        System.out.printf("Number of score below average is %d\n", belowAvg);
        
    }
}
