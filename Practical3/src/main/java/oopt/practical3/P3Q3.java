package oopt.practical3;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

import java.util.Scanner;

public class P3Q3 {
    public static void main(String[] args) {
        String[] item = {"Apples", "Bananas", "Oranges", "Grapes", "Mangoes"};
        int[] quantity = enterQuantity(item);
        System.out.printf("\n");
        double[] price = {2.00, 2.00, 2.50, 5.00,5.00};
        
        System.out.printf("\n");
        System.out.printf("%-15s %-10s %-10s\n", "Item", "Quantity", "Value (MYR)");
        double value;
        for(int i = 0; i < item.length; i++) {
            if (quantity[i] > 0) {
                value = quantity[i] * price[i];
                System.out.printf("%-15s %-10d %-10.2f\n", item[i], quantity[i], value);
            }
        }
        
    }
    public static int[] enterQuantity(String[] item) {
        Scanner sc = new Scanner(System.in);
        
        int[] quantity = new int[item.length];
        System.out.printf("%-15s %-10s\n", "Item", "Quantity");
        for(int i = 0; i < item.length; i++) {
            System.out.printf("%-15s ", item[i]);
            quantity[i] = sc.nextInt();
            sc.nextLine();
        }
        return quantity;
    }
    public static double[] enterPrice(String[] item) {
        Scanner sc = new Scanner(System.in);
        
        double[] price = new double[item.length];
        System.out.printf("%-15s %-10s\n", "Item", "Unit Cost (MYR)");
        for(int i = 0; i < item.length; i++) {
            System.out.printf("%-15s ", item[i]);
            price[i] = sc.nextDouble();
            sc.nextLine();
        }
        return price;
    }
}
