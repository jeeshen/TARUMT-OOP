/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package oopt.practical2;

public class P2Q3 {
    public static double celsiusToFahrenheit (double celsius) {
        return (celsius * 9 /5) + 32;
    }
    public static double fahrenheitToCelsius(double fahrenheit) {
        return (fahrenheit - 32) * 5 / 9;
    }
    public static void main(String[] args) {
        System.out.printf("Celsius\tFahrenheit\n");
        for (double i = 0; i <=50; i+=10) {
            System.out.printf("%.1f\t%.4f\n", i, celsiusToFahrenheit(i));
        }
        System.out.printf("\nFahrenheit\tCelsius\n");
        for (double i = 50; i <= 100;i+=10) {
            System.out.printf("%.1f\t\t%.4f\n", i, fahrenheitToCelsius(i));
        }
    }
}
