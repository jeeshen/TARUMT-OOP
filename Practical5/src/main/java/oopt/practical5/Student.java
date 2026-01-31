package oopt.practical5;

public class Student {
    private String studentID;
    private String name;
    private String school;
    
    public Student(String studentID, String name, String school) {
        this.studentID = studentID;
        this.name = name;
        this.school = school;
    }
    
    public Student() {
        this("","","");
    }
    
    //setter
    public void setStudentID(String studentID) {
        this.studentID = studentID;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public void setSchool(String school) {
        this.school = school;
    }
    
    //getter
    
    public String getStudentID() {
        return this.studentID;
    }
    
    public String getName() {
        return this.name;
    }
    
    public String getSchool() {
        return this.school;
    }
    
    /*public boolean validateStudentID(Student student) {
        if(student.studentID.length()==6) {
            if(student.studentID.charAt(0) != 'A' && student.studentID.charAt(0) !='B')
                return false;
            
            for (int i = 1;i<student.studentID.length();i++){
                char letter = student.studentID.charAt(i);
                if(!Character.isDigit(letter))
                    return false;
            }
            return true;
        }
        else
            return false;
    }*/
    public static boolean validateStudentID(Student student) {
        boolean valid = true;
        char schoolCode = student.getStudentID().toUpperCase().charAt(0);
        String regNo = student.getStudentID().substring(1);
        
        if(regNo.length() != 5)
            valid = false;
        else {
            for(char d:regNo.toCharArray())
                if(!Character.isDigit(d))
                    valid = false;
            
            switch(schoolCode) {
                case 'A':
                    if(!student.getSchool().equals("FASC"))
                        valid = false;
                    break;
                case 'B':
                    if (!student.getSchool().equals("FAFB"))
                        valid = false;
                    break;  
                default:
                    valid = false;
                    break;
            }
        }
        return valid;
    }
    
    public String toString() {
        return String.format("Student ID: "+this.studentID);
    }
}
