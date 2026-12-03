
class Shape {

    void draw() {
        System.out.println("Drawing Shape");
    }
}

class Circle extends Shape {

    @Override
    void draw() {
        System.out.println("Drawing Circle");
    }
}

class Square extends Shape {

    @Override
    void draw() {
        System.out.println("Drawing Square");
    }
}

class Renderer {

    // Overloading
    void draw(Shape s) {
        System.out.println("Renderer: Shape");
    }

    void draw(Circle c) {
        System.out.println("Renderer: Circle");
    }

    void draw(Square s) {
        System.out.println("Renderer: Square");
    }

    public static void main(String[] args) {

        Renderer r = new Renderer();

        Circle c = new Circle();

        Shape s = c;

        System.out.println("Overloading:");

        r.draw(c);
        r.draw(s);

        System.out.println("\nOverriding:");

        s.draw();

        Shape s2 = new Square();

        s2.draw();
    }
}