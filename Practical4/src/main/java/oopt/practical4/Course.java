package oopt.practical4;

public class Course {
    private String courseTitle;
    private double feesPerStudent;
    private int noOfStudents;
    private String[] studentNames = new String[100];
    private static int courseCount = 0;
    
    public Course() {
        this.courseTitle = "";
        this.feesPerStudent = 0;
        courseCount++;
    }
    public Course(String courseTitle, double feesPerStudent) {
        this.courseTitle = courseTitle;
        this.feesPerStudent = feesPerStudent;
        courseCount++;  
    }
    
    //setter
    public void setCourseTitle(String courseTitle) {
        this.courseTitle = courseTitle;
    }
    
    public void setFeesPerStudent(double feesPerStudent) {
        this.feesPerStudent = feesPerStudent;
    }
    
    //getter
    public String getCourseTitle() {
        return this.courseTitle;
    }
    
    public double getFeesPerStudent() {
        return this.feesPerStudent;
    }
    
    public int getNoOfStudents() {
        return this.noOfStudents;
    }
    
    public String[] getStudentNames() {
        return this.studentNames;
    }
    
    //others
    public double calcFeesCollected() {
        return feesPerStudent * noOfStudents;
    }
    
    public void addStudent(String studName) {
            this.studentNames[noOfStudents] = studName;
            this.noOfStudents++;
    }
    
    public String toString() {
        return String.format("Course Title: %-10s\nFees Per Student: %-10.2f\nNo Of Student: %-10d\n", this.courseTitle, this.feesPerStudent, this.noOfStudents);
    }
}
