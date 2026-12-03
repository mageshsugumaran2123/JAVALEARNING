
class Calculator {

    // 1. Add two int values
    int add(int a, int b) {
        System.out.println("Two int method called");
        return a + b;
    }

    // 2. Add two double values
    double add(double a, double b) {
        System.out.println("Two double method called");
        return a + b;
    }

    // 3. Add one int and one double
    double add(int a, double b) {
        System.out.println("Int and double method called");
        return a + b;
    }

    // 4. Add three int values
    int add(int a, int b, int c) {
        System.out.println("Three values method called");
        return a + b + c;
    }

    // 5. Add any number of int values
    int add(int... numbers) {
        System.out.println("Varargs method called");

        int sum = 0;

        for (int n : numbers) {
            sum += n;
        }

        return sum;
    }

    // Circle area
    double area(double radius) {
        System.out.println("Circle area method called");
        return 3.14 * radius * radius;
    }

    // Rectangle area
    double area(double length, double width) {
        System.out.println("Rectangle area method called");
        return length * width;
    }

    // Triangle area
    double area(double base, double height, boolean isTriangle) {
        System.out.println("Triangle area method called");p9'9/9'/o9om7ub7jubn6h

        return 0.5 * base * height;
    }
}

public class Main {
    public static void main(String[] args) {

        Calculator c = new Calculator();

        System.out.println("Two int: " + c.add(10, 20));

        System.out.println("Two double: " + c.add(10.5, 20.5));

        System.out.println("Int and double: " + c.add(10, 20.5));

        System.out.println("Three values: " + c.add(10, 20, 30));

        System.out.println("Varargs: " + c.add(1, 2, 3, 4));

        // Tricky calls
        System.out.println("add(5, 10L): " + c.add(5, 10L));

        System.out.println("add('a', 1): " + c.add('a', 1));

        System.out.println("add(): " + c.add());

        // Area methods
        System.out.println("Circle: " + c.area(5));

        System.out.println("Rectangle: " + c.area(10, 5));

        System.out.println("Triangle: " + c.area(10, 5, true));
    }
}
