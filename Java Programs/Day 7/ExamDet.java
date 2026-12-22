abstract class Question {
    String questionText;
    final int maxMarks;
    Question(String text, int marks) {
        questionText = text;
        maxMarks = marks;
    }
    void display() {
        System.out.println("Question: " + questionText);
        System.out.println("Maximum Marks: " + maxMarks);
    }
    abstract void evaluate(String answer);
}
class MCQ extends Question {
    String correctAnswer;
    MCQ(String text, int marks, String correct) {
        super(text, marks);
        correctAnswer = correct;
    }
    void evaluate(String answer) {
        if (answer.equalsIgnoreCase(correctAnswer))
            System.out.println("Correct! Marks: " + maxMarks);
        else
            System.out.println("Wrong Answer! Marks: 0");
    }
}
class Descriptive extends Question {
    Descriptive(String text, int marks) {
        super(text, marks);
    }
    void evaluate(String answer) {
        if (answer.length() > 20)
            System.out.println("Answer accepted. Marks: " + maxMarks);
        else
            System.out.println("Answer too short. Marks: 0");
    }
}
public class ExamDet {
    public static void main(String[] args) {
        Question q1 = new MCQ("Java is a programming language?", 5, "Yes");
        q1.display();
        q1.evaluate("Yes");
        System.out.println();
        Question q2 = new Descriptive("Explain Java", 10);
        q2.display();
        q2.evaluate("Java is an object oriented programming language");
    }
}
