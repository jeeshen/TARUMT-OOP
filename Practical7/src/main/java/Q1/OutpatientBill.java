
package Q1;

public class OutpatientBill extends PatientBill{
    private static double registrationFees = 30;
    private double consultationFees;
    
    public OutpatientBill(String name, double consultationFees) {
        super(name);
        this.consultationFees = consultationFees;
    }
    
    public double getConsultationFees() {
        return consultationFees;
    }
    
    public static double getRegistrationFees() {
        return registrationFees;
    }
    
    public void setConsultationFees(double consultationFees) {
        this.consultationFees = consultationFees;
    }
    
    public void setRegistrationFees(double registrationFees) {
        OutpatientBill.registrationFees = registrationFees;
    }
    
    public double calculateTotalCharges() {
        return consultationFees + registrationFees;
    }
    
    public String toString() {
        return super.toString()+
                "\nPatient Type: Outpatient"+
                "\n---------------------------------------"+
                "\nRegistration Fees: RM"+registrationFees+
                "\nConsultation Fees: RM"+consultationFees+
                "\n---------------------------------------"+
                "\nTotal Charges: RM"+calculateTotalCharges();
    }
}
