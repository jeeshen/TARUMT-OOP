package oopt.practical4;

public class Employee {
    private String name;
    private double salary;
    
    //constructor
    public Employee (String employeeName, double currentSalary) {
        this.name = employeeName;
        this.salary = currentSalary;
    }
    
    //no arg constructor
    Employee () {
        this("",0.0);
    }
    
    Employee (String name) {
        this(name,0.0);
    }
    
    //getters/ accessors
    public String getName() {
        return this.name;
    }
    
    public double getSalary() {
        return this.salary;
    }
    
    //setters / mutator
    public void setName (String name) {
       this.name = name;
    }
    
    public void setSalary (double salary) {
        this.salary = salary;
    }
    
    public void raiseSalary (double percent) {
        salary = salary + (salary + percent/100.0);
    }
}
