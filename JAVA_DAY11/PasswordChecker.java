import java.util.Scanner;
public class PasswordChecker {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String password = "java123";
        for (int i = 1; i <= 3; i++) {
            System.out.print("Enter password: ");
            String input = sc.nextLine();
            if (input.equals(password)) {
                System.out.println("Login successful");
                break;
            }
            System.out.println("Wrong password");
            if (i == 3) {
                System.out.println("Access denied");
            }
        }
    }
}