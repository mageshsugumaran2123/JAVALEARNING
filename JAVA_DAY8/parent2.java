class Parent {
    protected void display() {
        System.out.println("Parent");
    }
}

class Child extends Parent {
    public void display() {
        System.out.println("Child");
    }
}

public class parent2 {
    public static void main(String[] args) {
        Parent obj = new Child();
        obj.display();
    }
}