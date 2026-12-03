 
class GradeProcessor {

    static void calculate(int m1, int m2, int m3,
                          double w1, double w2, double w3) {

        double average = (m1 * w1 + m2 * w2 + m3 * w3)
                         / (w1 + w2 + w3);

        String grade = average >= 90 ? "A" :
                       average >= 75 ? "B" :
                       average >= 60 ? "C" : "F";

        boolean pass = average >= 40 &&
                ((m1 >= 35 && m2 >= 35) ||
                 (m1 >= 35 && m3 >= 35) ||
                 (m2 >= 35 && m3 >= 35));

        System.out.println("\nMarks: " + m1 + ", " + m2 + ", " + m3);
        System.out.println("Average: " + average);
        System.out.println("Grade: " + grade);
        System.out.println("Result: " + (pass ? "PASS" : "FAIL"));
    }

    public static void main(String[] args) {

        double w1 = 1.0;
        double w2 = 1.0;
        double w3 = 1.0;

        calculate(95, 92, 98, w1, w2, w3);
        calculate(80, 78, 85, w1, w2, w3);
        calculate(50, 40, 20, w1, w2, w3);
        calculate(80, 20, 20, w1, w2, w3);
    }
}