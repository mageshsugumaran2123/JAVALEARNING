abstract class Vehicle {

    final String regNo;
    double rate;

    Vehicle(String regNo, double rate) {
        this.regNo = regNo;
        this.rate = rate;
    }

    double baseRent(int days) {
        return rate * days;
    }

    abstract double calculateRent(int days);
}

class Car extends Vehicle {

    Car(String regNo, double rate) {
        super(regNo, rate);
    }

    @Override
    double calculateRent(int days) {
        return baseRent(days) + 500;
    }
}

class Bike extends Vehicle {

    Bike(String regNo, double rate) {
        super(regNo, rate);
    }

    @Override
    double calculateRent(int days) {
        return baseRent(days);
    }
}

public class RentTest {
    public static void main(String[] args) {

        Vehicle car = new Car("TN38AB1234", 1500);
        Vehicle bike = new Bike("TN38CD5678", 500);

        System.out.println("Car rent: " +
            car.calculateRent(3));

        System.out.println("Bike rent: " +
            bike.calculateRent(3));
    }
}