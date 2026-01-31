package oopt.practical4;

public class Student {
    private String id;
    private String name;
    private int numQuiz;
    private int totalScore;
    private static int quizContribute;
    
    public Student() {
        this.id = "";
        this.name = "";
        this.numQuiz = 0;
        this.totalScore = 0;
    }
    
    public Student(String id, String name) {
        this.id = id;
        this.name = name;
        this.numQuiz = 0;
        this.totalScore = 0;
    }
    
    //getter
    public String getId () {
        return id;
    }
    
    public String getName() {
        return name;
    }
    
    public int getNumQuiz() {
        return numQuiz;
    }
    
    public int getTotalScore() {
        return totalScore;
    }
    
    //setter
    public void setId (String id) {
        this.id = id;
    }
    
    public void setName (String name) {
        this.name = name;
    }
    
    public void setNumQuiz(int numQuiz) {
        this.numQuiz = numQuiz;
    }
    
    public void setQuizScore (int totalQuizScore) {
        this.totalScore = totalQuizScore;
    }
    
    //other method
    public void addQuiz (int score) {
        this.numQuiz++;
        this.totalScore += score;
    }
    
    public double getAverageScore() {
        return totalScore / numQuiz;
    }
    
    public static void setQuizContribute (int percentage) {
        quizContribute = percentage;
    }
    
    public int getContribution() {
        return Student.quizContribute;
    }
    
    public double getQuizOf20 () {
        return getAverageScore() / 10  * quizContribute;
    }
}
