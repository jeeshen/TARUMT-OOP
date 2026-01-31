
package Q2;

public abstract class PatientBill implements Comparable {
    protected int visitID;
    protected String name;
    private int lastAssignedID= 100;
    
    public PatientBill(String name) {
        visitID = lastAssignedID;
        this.name = name;
    }
    
    public int getVisitID() {
        return this.visitID;
    }
    
    public String getName() {
        return this.name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public abstract double calculateTotalCharges();
    
    public String toString() {
        return "\nVisit ID: "+visitID+
                "\nPatient Name: "+name;
    }
    
    public int compareTo(Object o ){
        String name = ((PatientBill)o).getName();
        return this.getName().compareTo(name);
    }
}