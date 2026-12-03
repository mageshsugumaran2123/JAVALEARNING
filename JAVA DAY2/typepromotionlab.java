
class TypePromotion {

    public static void main(String[] args) {

        // 1. byte + byte gives int
        byte a = 10;
        byte b = 20;

        Object result1 = a + b;

        System.out.println("Byte + Byte = " + result1);
        System.out.println("Type = " + result1.getClass().getSimpleName());

        // 2. char + int gives int
        char ch = 'A';
        int num = 10;

        Object result2 = ch + num;

        System.out.println("\nChar + Int = " + result2);
        System.out.println("Type = " + result2.getClass().getSimpleName());

        // 3. Compound assignment
        int x = 5;
        x *= 2.5;

        System.out.println("\nCompound Assignment = " + x);

        // 4. Integer division
        int p = 5;
        int q = 2;

        System.out.println("\nInteger Division = " + (p / q));

        // Floating-point division
        System.out.println("Floating Division = " + (5.0 / 2));

        // 5. int to float precision loss
        int value = 16777217;
        float f = value;

        System.out.println("\nOriginal int = " + value);
        System.out.println("Converted float = " + f);
    }
}