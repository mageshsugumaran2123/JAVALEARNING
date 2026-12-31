class BinaryToDecimal {
    public static void main(String[] args) {
        int binary = 1011;
        int decimal = 0;
        int base = 1;
        while (binary > 0) {
            int rem = binary % 10;
            decimal = decimal + rem * base;
            base = base * 2;
            binary = binary / 10;
        }
        System.out.println(decimal);
    }
}