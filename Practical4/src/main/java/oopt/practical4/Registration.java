package oopt.practical4;

public class Registration {
    private int regNo;
    private Owner owner;
    private Car car;
    private static int lastAssignedNum = 1001;
    
    public Registration (Owner owner, Car car) {
        this.regNo = lastAssignedNum;
        this.owner = owner;
        this.car = car;
        lastAssignedNum++;
    }
    
    public int getRegNo(){
        return this.regNo;
    }
    
    public static int getLastAssignedNum() {
        return Registration.lastAssignedNum;
    }
    
    public String toString() {
        return String.format("%-10d %-20s %-80s",this.regNo, this.owner,this.car);
    }
}
