public class SwitchStatement {
    public static void main(String[] args) {
        int choice = 2;
        switch (choice) {
            case 1:
                System.out.println("Addition");
                break;
            case 2:
                System.out.println("Subtraction");
                break;
            default:
                System.out.println("Invalid choice");
        }
    }
}