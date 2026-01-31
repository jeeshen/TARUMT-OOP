
package Q1;

/**
 *
 * @author htbac
 */
public class Q1 {
    public static void displayBill(PatientBill[] patientArr) {
        for(PatientBill p:patientArr) {
            System.out.println(p);
            System.out.println("=================================================");
        }
    }
    public static void computeTotalCharges(PatientBill[] patientArr){
        displayBill(patientArr);
        double sumOfTotalCharges=0;
        for(PatientBill p : patientArr){
            sumOfTotalCharges += p.calculateTotalCharges();
        }
        System.out.println("Sum of total charges : RM"+ sumOfTotalCharges);
    }
    public static void main(String[] args) {
       PatientBill[] patientArr={
           new InpatientBill("Danny",200.0,100.0,'S',3),
           new InpatientBill("Bobby",150.0,200.0,'P',5),
           new OutpatientBill("Abby",300.0),
           new OutpatientBill("Catherine",200.0)
       };
       //displayBill(patientArr);
       computeTotalCharges(patientArr);
    }
}
