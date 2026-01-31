
package Q1;

public class InpatientBill extends PatientBill{
    private static double standardRate = 100;
    private static double privateRate = 200;
    private double specialistCharges;
    private char roomType;
    private int durationOfStay;
    private double labCharges;
    
    public InpatientBill(String name, double specialistCharges, double labCharges,char roomType, int durationOfStay) {
        super(name);
        this.specialistCharges = specialistCharges;
        this.roomType = roomType;
        this.durationOfStay = durationOfStay;
        this.labCharges = labCharges;
    }
    
    public static double getStandardRate() {
        return standardRate;
    }
    
    public static double getPrivateRate() {
        return privateRate;
    }
    
    public double getSpecialistCharges() {
        return specialistCharges;
    }
    
    public double getLabCharges() {
        return labCharges;
    }
    
    public char getRoomType() {
        return roomType;
    }
    
    public int getDurationOfStay() {
        return durationOfStay;
    }
    
    public void setDurationOfStay(int durationOfStay) {
        this.durationOfStay = durationOfStay;
    }
    
    public void setRoomType(char roomType) {
        this.roomType = roomType;
    }
    
    public void setSpecialistCharges(double specialistCharges) {
        this.specialistCharges = specialistCharges;
    }
    
    public static void setPrivateRate(double privateRate) {
        InpatientBill.privateRate = privateRate;
    }
    
    public static void setStandardRate(double standardRate) {
        InpatientBill.standardRate = standardRate;
    }
    
    public  double calculateTotalCharges() {
        double roomRate = (roomType == 'S') ? standardRate : privateRate;
        double roomCharges = roomRate * durationOfStay;
        return specialistCharges + labCharges + roomCharges;
    }
    
    public String toString() {
        return super.toString()+
                "\nPatient Type: Inpatient"+
                "\nDuration of Stay: "+durationOfStay+
                "\nRoom Rate: RM"+((roomType == 'S')?standardRate : privateRate)+
                "\n---------------------------------------"+
                "\nSpecialist Charges: RM"+specialistCharges+
                "\nLab Charges: RM"+labCharges+
                "\nRoom Charges: RM"+(((roomType == 'S')?standardRate : privateRate)*durationOfStay)+      
                "\n---------------------------------------"+
                "\nTotal Charges: RM"+calculateTotalCharges();
    }
}
