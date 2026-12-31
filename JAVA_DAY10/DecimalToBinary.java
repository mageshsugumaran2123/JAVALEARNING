class DecimalToBinary {
    public static void main(String[] args) {
        int n = 59;
        String binary = Integer.toBinaryString(n);
        int count = 0;
        int max = 0;
        for (int i = 0; i < binary.length(); i++) {
            if (binary.charAt(i) == '1')
                count++;
            else
                count = 0;
            if (count > max)
                max = count;
        }
        System.out.println(binary);
        System.out.println("Maximum: " + max);
    }
}