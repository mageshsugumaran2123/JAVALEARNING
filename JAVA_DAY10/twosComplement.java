class twosComplement {
    public static void main(String[] args) {
        int n = 0b0101;
        int ones = ~n & 0b1111;
        int twos = (ones + 1) & 0b1111;
        int sum = (n + twos) & 0b1111;
        System.out.println("1's: " +
                Integer.toBinaryString(ones));
        System.out.println("2's: " +
                Integer.toBinaryString(twos));
        if (sum == 0)
            System.out.println("Verified");
        else
            System.out.println("Not Verified");
    }
}