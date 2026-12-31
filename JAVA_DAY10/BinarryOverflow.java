class  BinarryOverflow {
    public static void main(String[] args) {
        int a = 0b1111;
        int b = 0b0001;
        int bits = 4;
        int sum = a + b;
        String binary = Integer.toBinaryString(sum);
        System.out.println(binary);
        if (binary.length() > bits)
            System.out.println("Overflow");
        else
            System.out.println("No Overflow");
    }
}