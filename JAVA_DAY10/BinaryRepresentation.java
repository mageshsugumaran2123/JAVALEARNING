class BinaryRepresentation {
    public static void main(String[] args) {
        int n = 13;
        String binary = "";
        int count = 0;
        if (n == 0)
            binary = "0";
        while (n > 0) {
            int rem = n % 2;
            binary = rem + binary;
            if (rem == 1)
                count++;
            n = n / 2;
        }
        System.out.println(binary);
        System.out.println("Count: " + count);
        if (count % 2 == 0)
            System.out.println("Even");
        else
            System.out.println("Odd");
    }
}