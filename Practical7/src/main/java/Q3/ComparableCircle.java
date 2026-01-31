
package Q3;

public class ComparableCircle extends Circle implements Comparable, Colorable {
  public ComparableCircle(double radius){
      super(radius);
  }
  
  public int compareTo(Object o ){
      if(this.getRadius () > ((ComparableCircle)o).getRadius())
      return 1;
      else if (this.getRadius () > ((ComparableCircle)o).getRadius())
          return -1;
      else 
          return 0;
  }
   public void howToColor(){
       System.out.println("Color the circle in red.");
   }
}
