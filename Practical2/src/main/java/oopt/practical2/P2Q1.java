/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package oopt.practical2;

public class P2Q1 {

    public static void main(String[] args) {
        System.out.printf("%-6s %-10s %s\n", "Number", "Squareroot", "Cube");
        for (int i = 0; i < 21; i+=2) {
            System.out.printf("%-6d %-10.4f %-5.4f\n", i, Math.sqrt((double)i), Math.pow(i,3));
        }
    }
}
