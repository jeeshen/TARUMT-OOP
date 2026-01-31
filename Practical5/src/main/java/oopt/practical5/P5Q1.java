package oopt.practical5;
import java.util.Scanner;

public class P5Q1 {
    public static final String VOWELS = "aieou";
    public static int[] countVowels(String str){
       int[] occurences = {0,0,0,0,0};
       str = str.toLowerCase();
       
       if(str != null || !str.isEmpty()){
           for(Character c : str.toCharArray()){
               int indexFound = VOWELS.indexOf(c);
               if(indexFound != -1)
                   occurences[indexFound]++;
           }
       }
       return occurences;
    }
    
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a word: ");
        String str = sc.next();
        int[] occurences = countVowels(str);
        
        System.out.print("The word '" + str + "' contains: \n");
        int i = 0; 
        for(char vowel: VOWELS.toCharArray()){
            System.out.println(vowel + ": "+ occurences[i]);
            i++;
        }

    }
}
