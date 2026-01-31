
package P6Q3;

public class P6Q3B {
    public static void printElements(Employee[] empArray) {
        for(Employee x:empArray) {
            System.out.println(x);
            System.out.println("Monthly Salary: "+x.calculateSalary());
        }
    }
    
    public static void testEquals(Employee[] empArray,Employee[] empArray2) {
        for(Employee e:empArray) {
            for (Employee e2:empArray2) {
                System.out.println(e.getName()+" == "+e2.getName()+": "+e.equals(e2));
            }
            System.out.println("\n");
        }
    }
    
    public static void main(String[] args) {
        Employee[] empArray = {new Employee("Aby",2010,5000),
                             new CommissionEmployee("Ben",2007,5500,2000),
                               new Clerk("Catherine",2020,3000,500,10)};  
        
        printElements(empArray);
        
        Employee[] empArray2 = {new Employee("Aby",2010,5000),
                             new CommissionEmployee("Ben",2007,5500,2000),
                               new Clerk("Catherine",2020,3000,500,10)};  
        
        testEquals(empArray,empArray2);
    }
}
