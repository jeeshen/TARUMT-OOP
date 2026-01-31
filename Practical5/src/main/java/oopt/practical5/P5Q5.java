
package oopt.practical5;

public class P5Q5 {
    public static void main(String[] args) {
        Student[] studentArr ={ new Student("A12345","Jee","FASC"),
        new Student("B12345","Tew","FAFB"),
        new Student("C12345","Chee","FASC"),
        new Student("D12345","Teng","FAFB"),
        new Student("E12345","Ang","FASC")};
        
        for (Student stud:studentArr) {
            System.out.println(stud);
            System.out.println(Student.validateStudentID(stud));
        }
    }
}
