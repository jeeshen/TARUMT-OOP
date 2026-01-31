package oopt.practical5;
import java.util.Scanner;

public class P5Q3 {
    public static void main(String[] args) {
        if(args.length < 3) {
            System.out.println("Usage: java P5Q3 <given name> [surname] <title>");
            System.exit(1);
        }
        
        String surname="",givenName,fullName="",title;
        for(int i =0; i<args.length-1;i++) {
            givenName = args[i].toLowerCase();
            if (givenName.charAt(0) == '['){
                givenName = givenName.replace("[","");
                givenName = givenName.replace("]", "");
                givenName = Character.toUpperCase(givenName.charAt(0)) + givenName.substring(1);
                surname = givenName;
            }
            else {
                givenName = Character.toUpperCase(givenName.charAt(0)) + givenName.substring(1);
            }
            fullName += givenName + " ";
        }
        title = args[args.length-1].toLowerCase();
        title = Character.toUpperCase(title.charAt(0))+title.substring(1);
        
        System.out.println("To: "+fullName);
        System.out.println("Wishing you a Merry Christmas, "+ title+ " " +surname+".");
    }
}
//cd C:\Users\htbac\OneDrive\Documents\NetBeansProjects\Practical5\src\main\java
//javac -d . oopt/practical5/P5Q3.java
//java oopt.practical5.P5Q3 <given name> [surname] <title>
//java oopt.practical5.P5Q3 John [Doe] Mr
