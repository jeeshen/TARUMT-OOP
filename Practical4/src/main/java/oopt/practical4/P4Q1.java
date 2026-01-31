package oopt.practical4;

public class P4Q1 {

    public static void main(String[] args) {
        //1a
        //Employee employee = new Employee("Teng", 3500);
        //System.out.println("Salary before: "+employee.salary);
        //employee.raiseSalary(8);
        //System.out.println("Salary after: "+employee.salary);
       Employee employee = new Employee("Teng", 3500);
      
       System.out.println("Salary before: "+employee.getSalary());
       employee.raiseSalary(8);
       System.out.println("Salary after: "+employee.getSalary());
       
       //1c
       Employee employee1 = new Employee();
       employee1.setName("Teng");
       employee1.setSalary(800);
       Employee employee2 = new Employee("Tew");
       employee2.setSalary(800);
       
       if (employee1.getSalary() > employee2.getSalary())
           System.out.println(employee1.getName()+" has higher salary (RM "+employee1.getSalary()+")");
       else
            System.out.println(employee2.getName()+" has higher salary (RM "+employee2.getSalary()+")");
       
        System.out.println("Total salary of 2 employees: "+(employee1.getSalary()+employee2.getSalary()));
    }
}
