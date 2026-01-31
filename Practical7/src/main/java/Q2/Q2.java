
package Q2;

/**
 *
 * @author htbac
 */
public class Q2 {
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
       //computeTotalCharges(patientArr);
       patientArr=selectionSort(patientArr);
    }
    public static PatientBill[] selectionSort(PatientBill[] patientArr){
        for(int i =0;i< patientArr.length;++i){
            int smallestIndex=i;
            for(int j= i+1;j<patientArr.length;++j){
                if(patientArr[j].compareTo(patientArr[smallestIndex])<0){
                    smallestIndex=j;
                }
            }
            PatientBill temp= patientArr[i];
            patientArr[i]=patientArr[smallestIndex];
            patientArr[smallestIndex]=temp;
        }
        return patientArr;
    }
}
