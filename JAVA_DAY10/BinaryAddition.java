class BinaryAddition {
    public static void main(String[] args) {
        int a = 1011, b = 1101;
        int carry = 0, result = 0, place = 1;
        while (a > 0 || b > 0 || carry > 0) {
            int sum = a % 10 + b % 10 + carry;
            result = result + (sum % 2) * place;
            carry = sum / 2;
            a = a / 10;
            b = b / 10;
            place = place * 10;
        }
        System.out.println(result);
    }
}