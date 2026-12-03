
class Printer {

    void print(int a) {
        System.out.println("Integer: " + a);
    }

    void print(long a) {
        System.out.println("Long: " + a);
    }

    void print(double a) {
        System.out.println("Double: " + a);
    }

    void print(char a) {
        System.out.println("Character: " + a);
    }

    void print(String a) {
        System.out.println("String: " + a);
    }

    void print(int[] a) {
        System.out.print("Integer Array: ");

        for (int n : a) {
            System.out.print(n + " ");
        }

        System.out.println();
    }

    void print(Object a) {
        System.out.println("Object: " + a);
    }

    void print(String... a) {
        System.out.print("String Varargs: ");

        for (String s : a) {
            System.out.print(s + " ");
        }

        System.out.println();
    }

    public static void main(String[] args) {

        Printer p = new Printer();

        // Normal calls
        p.print(100);
        p.print(100L);
        p.print(10.5);
        p.print('A');
        p.print("Hello");

        p.print(new int[]{10, 20, 30});

        // Widening
        short s = 10;
        byte b = 20;
        float f = 25.5f;

        p.print(s);  // short -> int
        p.print(b);  // byte -> int
        p.print(f);  // float -> double

        // Boxing and reference widening
        Integer i = 100;
        Character ch = 'A';

        p.print(i);  // Object overload
        p.print(ch); // Object overload

        // Null calls
        p.print((String) null);
        p.print((int[]) null);

        // String varargs
        p.print("a", "b");

        // String array passed to varargs
        p.print(new String[]{"a", "b"});
    }
}