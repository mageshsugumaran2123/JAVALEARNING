abstract class Question {

    String text;
    final int marks;

    Question(String text, int marks) {
        this.text = text;
        this.marks = marks;
    }

    abstract int evaluate(String answer);

    void display() {
        System.out.println("Question: " + text);
        System.out.println("Maximum marks: " + marks);
    }
}

class MCQ extends Question {

    MCQ(String text, int marks) {
        super(text, marks);
    }

    @Override
    int evaluate(String answer) {
        if (answer.equalsIgnoreCase("Java")) {
            return marks;
        }
        return 0;
    }
}

class Descriptive extends Question {

    Descriptive(String text, int marks) {
        super(text, marks);
    }

    @Override
    int evaluate(String answer) {
        if (answer.toLowerCase().contains("inheritance")) {
            return marks;
        }
        return 0;
    }
}

public class Examination {
    public static void main(String[] args) {

        Question q1 = new MCQ(
            "Which language runs on JVM?", 2);

        Question q2 = new Descriptive(
            "Name an OOP concept", 5);

        q1.display();
        System.out.println("Score: " + q1.evaluate("Java"));

        q2.display();
        System.out.println("Score: " +
            q2.evaluate("Inheritance is an OOP concept"));
    }
}