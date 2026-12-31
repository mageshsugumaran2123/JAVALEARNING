import java.util.Scanner;
public class PropertyAnalyzer {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        System.out.println("1. Positive or Negative");
        System.out.println("2. Even or Odd");
        System.out.println("3. Divisible by 5");
        System.out.println("4. Palindrome");
        System.out.print("Enter your choice: ");
        int choice = sc.nextInt();
        switch (choice) {
            case 1:
                if (n > 0)
                    System.out.println("Positive");
                else if (n < 0)
                    System.out.println("Negative");
                else
                    System.out.println("Zero");
                break;
            case 2:
                if (n % 2 == 0)
                    System.out.println("Even");
                else
                    System.out.println("Odd");
                break;
            case 3:
                if (n % 5 == 0)
                    System.out.println("Divisible by 5");
                else
                    System.out.println("Not divisible by 5");
                break;
            case 4:
                int temp = n;
                long rev = 0;
                while (temp > 0) {
                    int rem = temp % 10;
                    rev = rev * 10 + rem;
                    temp = temp / 10;
                }
                if (n == rev)
                    System.out.println("Palindrome");
                else
                    System.out.println("Not a Palindrome");
                break;
            default:
                System.out.println("Invalid choice");
        }
    }
}