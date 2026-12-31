import java.util.Scanner;
public class PrimeAnalyzer {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter starting number: ");
        int start = sc.nextInt();
        System.out.print("Enter ending number: ");
        int end = sc.nextInt();
        int count = 0;
        for (int i = start; i <= end; i++) {
            if (i < 2)
                continue;
            boolean prime = true;
            for (int j = 2; j < i; j++) {
                if (i % j == 0) {
                    prime = false;
                    break;
                }
            }
            if (prime == false)
                continue;
            System.out.println(i);
            count++;
            if (count == 5)
                break;
        }
    }
}