
package P6Q3;

public class Clerk extends Employee {
    private double allowance;
    private int overtimeHours;
    private static double overtimeRate = 1.5;
    
    public Clerk(String name, int yearJoined, double basicSalary,double allowance,int overtimeHours) {
        super(name,yearJoined,basicSalary);
        this.allowance = allowance;
        this.overtimeHours = overtimeHours;
    }
    
    public double getAllowance() {
        return this.allowance;
    }
    
    public int getOvertimehours() {
        return this.overtimeHours;
    }
    
    public void setAllowance(double allowance) {
        this.allowance = allowance;
    }
    
    public void setOvertimeHours(int overtimeHours) {
        this.overtimeHours = overtimeHours;
    }
    
    public static void setOvertimeRate(double overtimeRate) {
        Clerk.overtimeRate = overtimeRate;
    }
    
    public String toString() {
        return super.toString()+
                "\nAllowance: "+this.allowance+
                "\nOvertime Hours:"+this.overtimeHours+
                "\nOvertime Rate: "+overtimeRate;
    }
    
    public double calculateSalary() {
        return getBasicSalary() + allowance + (overtimeHours * overtimeRate);
    }
    
    //q3c
    public boolean  equals(Object o) {
        if (o instanceof Clerk) {
            if(((Clerk)o).getName().equals(super.getName()))
                return true;
        }
        return false;
    }
}
