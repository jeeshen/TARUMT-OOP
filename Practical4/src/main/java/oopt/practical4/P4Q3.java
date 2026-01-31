package oopt.practical4;

public class P4Q3 {
    public static void main (String[] args) {
        Student student1 = new Student();
        student1.setId("S0001");
        student1.setName("Tew");
        Student student2 = new Student("S0002", "CHEEBAI");
        
        student1.addQuiz(8);
        student1.addQuiz(9);
        student1.addQuiz(10);
        
        student2.addQuiz(5);
        student2.addQuiz(5);
        student2.addQuiz(5);
        
        Student.setQuizContribute(20);
        
        System.out.println("Student 1:");
        System.out.println("ID: "+student1.getId()+
                "\nName: "+student1.getName()+
                "\nNumber of quiz taken: "+student1.getNumQuiz()+
                "\nTotal quiz score: "+student1.getTotalScore()+
                "\nAverage score: "+student1.getAverageScore()+
                "\nContribution Mark: "+student1.getQuizOf20());
        System.out.print("\n");
        System.out.println("Student 2:");
        System.out.println("ID: "+student2.getId()+
                "\nName: "+student2.getName()+
                "\nNumber of quiz taken: "+student2.getNumQuiz()+
                "\nTotal quiz score: "+student2.getTotalScore()+
                "\nAverage score: "+student2.getAverageScore()+
                "\nContribution Mark: "+student2.getQuizOf20());
    }
}
