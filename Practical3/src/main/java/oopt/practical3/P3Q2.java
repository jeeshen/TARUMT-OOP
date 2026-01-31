/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package oopt.practical3;

/**
 *
 * @author htbac
 */
public class P3Q2 {
    public static void main(String[] args) {
        int[] list = {1,-2,4,5,10,200,-32,-22};
        findSmallest(list);
    }
    
    public static void findSmallest(int[] list) {
        int index = 0;
        int smallest = 999;
        if (list.length > 1) {
            for (int i = 0; i < list.length ; i++) {
                if (list[i] < smallest) {
                    smallest = list[i];
                    index = i;
                }
            }
            System.out.printf("The index of the min is %d which is value is %d", index, smallest);
        }
        else {
            System.out.println("The array has less than 1 element");
        }
    }
}
