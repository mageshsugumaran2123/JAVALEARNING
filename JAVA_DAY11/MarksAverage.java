import java.util.Scanner;
public class MarksAverage {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int sum = 0;
        int count = 0;
        for (int i = 1; i <= 10; i++) {
            System.out.print("Enter marks: ");
            int mark = sc.nextInt();
            if (mark == -1) {
                break;
            }
            if (mark < 0 || mark > 100) {
                continue;
            }
            sum = sum + mark;
            count++;
        }
        if (count > 0) {
            double avg = (double) sum / count;
            System.out.println("Total: " + sum);
            System.out.println("Valid students: " + count);
            System.out.println("Average: " + avg);
        } else {
            System.out.println("No valid marks");
        }
    }
}