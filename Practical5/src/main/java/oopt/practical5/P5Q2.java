package oopt.practical5;
import java.util.Scanner;

public class P5Q2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String oriStr = sc.nextLine();
        
        String newStr = oriStr.toUpperCase();
        char[] vowels = {'A','E','I','O','U'};
        for(char v:vowels)
            newStr = newStr.replace(v,'x');
        System.out.println("Modified String: "+newStr);
    }
}
