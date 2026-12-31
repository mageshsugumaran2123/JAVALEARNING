class HexadecimalEvenOdd {
    public static void main(String[] args) {
        String hex = "2F";
        char last = hex.charAt(hex.length() - 1);
        if (last == '0' || last == '2' ||
            last == '4' || last == '6' ||
            last == '8' || last == 'A' ||
            last == 'C' || last == 'E')
            System.out.println("Even");
        else
            System.out.println("Odd");
    }
}