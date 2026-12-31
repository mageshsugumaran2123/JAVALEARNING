import java.util.Scanner;
public class GradeAnalyzer {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your grade: ");
        char grade = sc.next().charAt(0);
        switch (grade) {
            case 'A':
                System.out.println("Excellent");
                System.out.println("Keep it up");
                break;
            case 'B':
                System.out.println("Good");
                System.out.println("Well done");
                break;
            case 'C':
            case 'D':
                System.out.println("Average");
                System.out.println("Need improvement");
                break;
            case 'F':
                System.out.println("Fail");
                System.out.println("Work harder");
                break;
            default:
                System.out.println("Invalid grade");
        }
    }
}