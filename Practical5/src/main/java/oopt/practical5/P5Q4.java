package oopt.practical5;
import java.util.Scanner;

public class P5Q4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a product code: ");
        String code = sc.nextLine();
        
        if(checkCode(code) == false)
            System.out.println("Invalid Product Code");
        else
            System.out.println("Valid Product Code");
    }
    public static boolean checkCode(String code) {
        if(code.length() == 8 ){
            for(int i=0;i<2;i++) {
                char letter = code.charAt(i);
                if(!Character.isLetter(letter)||!Character.isUpperCase(letter))
                    return false;
            }
            for(int i=2;i<8;i++){
                char letter = code.charAt(i);
                if(!Character.isDigit(letter))
                        return false;
            }
            return true;
        }
        else
            return false;
    }
 /*   public static boolean verifyProdCode(String prodCode) {
        boolean valid = true;
        if(prodCode.length() != 8) {
            valid = false;
        }
        else {
            String alphabetString = prodCode.substring(0,2);
            String digitsString = prodCode.substring(2);
            for(char c:alphabetString.toCharArray()){
                if(!Character.isAlphabetic(c))
                    valid = false;
            }
            for(char d:digitsString.toCharArray()) {
                if(!Character.isDigit(d))
                    valid = false;
            }
        }
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter a product code: ");
        String prodCode = sc.next();
        
        if (verifyProdCode(prodCode))
            System.out.println("Valid product code.");
        else
            System.out.println("Invalid product code");
    }*/
}
