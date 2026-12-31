public class SumOfDigitsDivisibleBy5 {
    public static void main(String[] args) {
        int count = 0;
        for (int i = 1; i <= 1000; i++) {
            int temp = i;
            int sum = 0;
            while (temp > 0) {
                int rem = temp % 10;
                sum = sum + rem;
                temp = temp / 10;
            }
            if (sum % 5 != 0) {
                continue;
            }
            System.out.println(i);
            count++;
            if (count == 5) {
                break;
            }
        }
    }
}