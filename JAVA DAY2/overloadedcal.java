
class Calculator {

    // Two int values
    int add(int a, int b) {
        System.out.println("Two int overload");
        return a + b;
    }

    // Two double values
    double add(double a, double b) {
        System.out.println("Two double overload");
        return a + b;
    }

    // One int and one double
    double add(int a, double b) {
        System.out.println("Int and double overload");
        return a + b;
    }

    // Three values
    int add(int a, int b, int c) {
        System.out.println("Three int overload");
        return a + b + c;
    }

    // Varargs
    int add(int... values) {

        System.out.println("Varargs overload");

        int sum = 0;

        for (int n : values) {
            sum += n;
        }

        return sum;
    }

    // Circle area
    double area(double radius) {

        System.out.println("Circle Area");

        return 3.14 * radius * radius;
    }

    // Rectangle area
    double area(double length, double width) {

        System.out.println("Rectangle Area");

        return length * width;
    }

    // Triangle area
    double area(double base, double height, boolean triangle) {

        System.out.println("Triangle Area");

        return 0.5 * base * height;
    }

    public static void main(String[] args) {

        Calculator c = new Calculator();

        System.out.println(c.add(10, 20));
        System.out.println(c.add(10.5, 20.5));
        System.out.println(c.add(10, 20.5));
        System.out.println(c.add(10, 20, 30));
        System.out.println(c.add(1, 2, 3, 4));

        // Tricky calls

        System.out.println(c.add(5, 10L));
        // Selects add(int, double): long widens to double.

        System.out.println(c.add('a', 1));
        // Selects add(int, int): char widens to int.

        System.out.println(c.add());
        // Selects varargs because no arguments are supplied.

        System.out.println(c.area(5));
        System.out.println(c.area(10, 20));
        System.out.println(c.area(10, 20, true));
    }
}