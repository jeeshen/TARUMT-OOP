
package P6Q3;

public class CommissionEmployee extends Employee {
    double grossSale;
    double commissionRate;
    
    public CommissionEmployee(String name, int yearJoined, double basicSalary, double grossSale) {
        super(name,yearJoined,basicSalary);
        this.grossSale = grossSale;
        this.commissionRate = 0.1;
    }
    
    public double getGrossSale() {
        return this.grossSale;
    }
    
    public double getCommissionRate() {
        return this.commissionRate;
    }
    
    public void setGrossSale(double grossSale) {
        this.grossSale = grossSale;
    }
    
    public void setCommissionRate(double commissionRate) {
        this.commissionRate = commissionRate;
    }
    
    public String toString() {
        return super.toString() +
                "\nGross Sale: "+grossSale+
                "\nComission Rate: "+commissionRate;
    }
    
    public double calculateSalary() {
        return getBasicSalary() + grossSale + commissionRate;
    }
    
    //q3c
    public boolean  equals(Object o) {
        if (o instanceof CommissionEmployee) {
            if(((CommissionEmployee)o).getName().equals(super.getName()))
                return true;
        }
        return false;
    }
}
