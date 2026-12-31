class BinarySubtraction {
    public static void main(String[] args) {
        int a = 0b1010;
        int b = 0b0011;
        int complement = (~b + 1) & 0b1111;
        int result = (a + complement) & 0b1111;
        System.out.println(Integer.toBinaryString(result));
    }
}