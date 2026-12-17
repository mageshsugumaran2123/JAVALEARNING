class Vehicle {

    String registrationNumber;
    String vehicleType;

    static int count = 0;

    Vehicle(String registrationNumber, String vehicleType) {

        this.registrationNumber = registrationNumber;
        this.vehicleType = vehicleType;

        count++;
    }

    static boolean sameCategory(Vehicle v1, Vehicle v2) {

        return v1.vehicleType.equalsIgnoreCase(
            v2.vehicleType
        );
    }

    static void displayCount() {

        System.out.println("Total Vehicles: " + count);
    }

    public static void main(String[] args) {

        Vehicle v1 = new Vehicle("TN38AB1001", "Car");
        Vehicle v2 = new Vehicle("TN38AB1002", "Bike");
        Vehicle v3 = new Vehicle("TN38AB1003", "Car");

        Vehicle.displayCount();

        System.out.println(
            "V1 and V2: " +
            Vehicle.sameCategory(v1, v2)
        );

        System.out.println(
            "V1 and V3: " +
            Vehicle.sameCategory(v1, v3)
        );
    }
}