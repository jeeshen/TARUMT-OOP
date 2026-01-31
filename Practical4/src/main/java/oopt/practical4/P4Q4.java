package oopt.practical4;
import java.util.Scanner;

public class P4Q4 {
    public static void main (String[] args) {
        Scanner sc = new Scanner(System.in);
        CarType[] carTypeArr = {new CarType("Toyota", "Vios", 1.5),
                                new CarType("Nissan","Teana",2.0),
                                new CarType("Honda","City",1.6)};
        
        Registration[] regArr = new Registration[6];
        for (int i =0; i < regArr.length; i++) {
            System.out.println("Registration No: " + Registration.getLastAssignedNum());
            
            //get owner details
            System.out.print("Enter Owner Name: ");
            String name = sc.nextLine();
            System.out.print("Enter IC No: ");
            String icNo = sc.next();
            Owner owner = new Owner(name,icNo);
            
            //get car details
            System.out.print("Enter Car Plate No: ");
            String carPlateNo = sc.next();
            System.out.print("Enter Car Color: ");
            String colour = sc.next();
            System.out.print("Enter Year Manufactured: ");
            int year = sc.nextInt();
            
            //select car type
            System.out.println("Car Types");
            System.out.println("---------");
            System.out.printf("%-10s %-10s %-10s\n","Make","Model","Capacity");
            int n = 1;
            for(CarType c:carTypeArr) {
                System.out.println("("+n+")"+c);
                n++;
            }
            System.out.print("Select Car Type: ");
            int selection = sc.nextInt();
            sc.nextLine();
            Car car = new Car(carPlateNo,colour,year,carTypeArr[selection-1]);
            regArr[i] = new Registration(owner,car);
            
            displayListing(regArr);
        }
    }    
    public static void displayListing(Registration[] regArr){
        System.out.printf("%-10s %-10s %-10s %-10s %-10s %-10s %-10s %-10s %-10s\n", "Reg No.", "Name", "IC No.", "Plate No.", "Color", "Year", "Make", "Model", "Capacity");

        for(Registration r : regArr)
            System.out.println(r);
    }
}
