
package P6Q3;

public class Employee {
    private String name;
    private int yearJoined;
    private double basicSalary;
    
    public Employee (String name, int yearJoined, double basicSalary) {
        this.name = name;
        this.yearJoined = yearJoined;
        this.basicSalary = basicSalary;
    }
    
    public String getName() {
        return this.name;
    }
    
    public int getYearJoined() {
        return this.yearJoined;
    }
    
    public double getBasicSalary() {
        return this.basicSalary;
    }
    
    public void setName(String name) {
         this.name = name;
    }
    
    public void setYearJoined(int yearJoined) {
        this.yearJoined = yearJoined;
    }
    
    public void setBasicSalary (double basicSalary) {
        this.basicSalary = basicSalary;
    }
    
    public String toString() {
        return "Name: "+name+
                "\nYear Joined: "+yearJoined+
                "\nBasic Salary: "+basicSalary;
    }
    
    public double calculateSalary() {
        return this.basicSalary;
    }
    
    //q3c
    public boolean  equals(Object o) {
        if (o instanceof Employee) {
            if(((Employee)o).getName().equals(this.name))
                return true;
        }
        return false;
    }
}
