
class Vehicle {

    static {
        System.out.println("1. Vehicle Static Block");
    }

    {
        System.out.println("3. Vehicle Instance Block");
    }

    Vehicle(String name) {

        System.out.println("4. Vehicle Constructor");

        describe();
    }

    void describe() {
        System.out.println("Vehicle Description");
    }
}

class Car extends Vehicle {

    static {
        System.out.println("2. Car Static Block");
    }

    String model = "BMW";

    {
        System.out.println("6. Car Instance Block");
    }

    Car() {
        this(4);
        System.out.println("8. Car No-arg Constructor");
    }

    Car(int seats) {

        super("Generic");

        System.out.println("7. Car Parameter Constructor");
        System.out.println("Seats: " + seats);
    }

    @Override
    void describe() {
        System.out.println("Car Model: " + model);
    }
}

class Test {

    public static void main(String[] args) {

        System.out.println("First Object:");
        new Car();

        System.out.println("\nSecond Object:");
        new Car();
    }
}