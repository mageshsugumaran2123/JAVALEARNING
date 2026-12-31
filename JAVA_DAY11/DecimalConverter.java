import java.util.Scanner;
public class DecimalConverter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter decimal number: ");
        int n = sc.nextInt();
        System.out.println("1. Binary");
        System.out.println("2. Octal");
        System.out.println("3. Hexadecimal");
        System.out.print("Enter your choice: ");
        int choice = sc.nextInt();
        int base;
        switch (choice) {
            case 1:
                base = 2;
                break;
            case 2:
                base = 8;
                break;
            case 3:
                base = 16;
                break;
            default:
                System.out.println("Invalid choice");
                return;
        }
        String result = "";
        String digits = "0123456789ABCDEF";
        if (n == 0) {
            result = "0";
        }
        while (n > 0) {
            int rem = n % base;
            result = digits.charAt(rem) + result;
            n = n / base;
        }
        System.out.println("Converted number: " + result);
    }
}