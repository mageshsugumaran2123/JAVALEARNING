
class BitTricks {

    // 1. Check Power of Two
    static boolean isPowerOfTwo(int n) {
        return n > 0 && (n & (n - 1)) == 0;
    }

    // 2. Count Set Bits
    static int countSetBits(int n) {

        int count = 0;

        while (n != 0) {
            count++;
            n = n & (n - 1);
        }

        return count;
    }

    // 3. Check Odd or Even
    static boolean isOdd(int n) {
        return (n & 1) != 0;
    }

    // 4. Multiply by 8
    static int multiplyBy8(int n) {
        return n << 3;
    }

    // 5. Divide by 4
    static int divideBy4(int n) {
        return n >> 2;
    }

    public static void main(String[] args) {

        // XOR SWAP
        int a = 10;
        int b = 20;

        System.out.println("Before Swap:");
        System.out.println("a = " + a);
        System.out.println("b = " + b);

        a = a ^ b;
        b = a ^ b;
        a = a ^ b;

        System.out.println("\nAfter Swap:");
        System.out.println("a = " + a);
        System.out.println("b = " + b);

        // Five Test Values
        int[] values = {2, 4, 7, 8, 10};

        System.out.println("\nBIT TRICKS:");

        for (int n : values) {

            System.out.println("\nNumber: " + n);

            System.out.println("Power of Two: "
                    + isPowerOfTwo(n));

            System.out.println("Set Bits: "
                    + countSetBits(n));

            System.out.println("Odd: "
                    + isOdd(n));

            System.out.println("Multiply by 8: "
                    + multiplyBy8(n));

            System.out.println("Divide by 4: "
                    + divideBy4(n));
        }

        // Difference between >> and >>>
        int negative = -8;

        System.out.println("\nSHIFT OPERATORS:");

        System.out.println("Original: " + negative);

        System.out.println("Right Shift >> : "
                + (negative >> 1));

        System.out.println("Unsigned Right Shift >>> : "
                + (negative >>> 1));
    }
}
