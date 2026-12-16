
import java.util.*;

class Shape {
    String name;

    Shape(String name) {
        this.name = name;
    }

    double area() {
        return 0;
    }
}

class Circle extends Shape {
    double radius;

    Circle(double radius) {
        super("Circle");
        this.radius = radius;
    }

    double area() {
        return 3.14 * radius * radius;
    }
}

class Rectangle extends Shape {
    double length, breadth;

    Rectangle(double length, double breadth) {
        super("Rectangle");
        this.length = length;
        this.breadth = breadth;
    }

    double area() {
        return length * breadth;
    }
}

class Triangle extends Shape {
    double base, height;

    Triangle(double base, double height) {
        super("Triangle");
        this.base = base;
        this.height = height;
    }

    double area() {
        return 0.5 * base * height;
    }
}

public class ShapeArea {
    public static void main(String[] args) {

        ArrayList<Shape> shapes = new ArrayList<>();

        shapes.add(new Circle(5));
        shapes.add(new Rectangle(10, 5));
        shapes.add(new Triangle(8, 6));

        double maxArea = 0;
        String largestShape = "";

        System.out.println("--- Shape Areas ---");

        for (Shape s : shapes) {

            System.out.println(s.name + " Area: " + s.area());

            if (s.area() > maxArea) {
                maxArea = s.area();
                largestShape = s.name;
            }
        }

        System.out.println("\nLargest Shape: " + largestShape);
        System.out.println("Largest Area: " + maxArea);
    }
}
