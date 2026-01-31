package oopt.practical4;
import java.util.Scanner;

public class P4Q5 {
    public static void main (String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Course Title: ");
        String courseTitle = sc.nextLine();
        System.out.print("Enter Fees Per Student: RM");
        double feesPerStudent = sc.nextDouble();
        Course course = new Course(courseTitle,feesPerStudent);
        
        System.out.print("Enter Number Of Student: ");
        int noOfStudents = sc.nextInt();
        sc.nextLine();
        for (int i = 0; i < noOfStudents; i++) {
            System.out.print("Enter Student "+(i+1)+" Name: ");
            String studentName = sc.nextLine();
            course.addStudent(studentName);
        }
        
        System.out.println("\n\nCourse Details:");
        System.out.println("Course Title: "+ course.getCourseTitle());
        System.out.println("Fees Per Student: RM"+ course.getFeesPerStudent());
        System.out.println("Total Fees Collected: RM"+course.calcFeesCollected());
        System.out.println("Student List:");
        
        String[] studentNames = course.getStudentNames();
        for (int i = 0; i<course.getNoOfStudents();i++) {
            System.out.println((i+1)+". " + studentNames[i]);
        }
    }
}
