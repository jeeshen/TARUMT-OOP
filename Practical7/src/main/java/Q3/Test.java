
package Q3;

public class Test {
 public static void main(String[] args){
     ComparableCircle[] circles = {
         new ComparableCircle(3.0), new ComparableCircle(4.0)
     };
     if(circles[0].compareTo(circles[1])==1)
         System.out.println("Circle 1 is larger than circle 2 ");
     else if (circles[0].compareTo(circles[1])==-1)
         System.out.println("Circle 2 is larger than circle 1 ");
     else 
         System.out.println("Circle 1 and crircle 2 is in the same size.");
     
     System.out.println("How to color circle 1:");
     circles[0].howToColor();
 }
}
