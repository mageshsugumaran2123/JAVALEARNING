
class Vehicle {

    String plate;
    String type;
    String ownerName;

    Vehicle(String plate) {
        this(plate, "Car", "Unknown");
    }

    Vehicle(String plate, String type) {
        this(plate, type, "Unknown");
    }

    Vehicle(String plate, String type, String ownerName) {
        this.plate = plate;
        this.type = type;
        this.ownerName = ownerName;
    }

    // Copy constructor
    Vehicle(Vehicle v) {
        this(v.plate, v.type, v.ownerName);
    }
}

class ParkingTicket {

    static final int VALET = 1;
    static final int COVERED = 2;
    static final int EV_CHARGING = 4;

    Vehicle vehicle;
    int extras;

    ParkingTicket(Vehicle vehicle, int extras) {
        this.vehicle = vehicle;
        this.extras = extras;
    }

    // Rate selection using ternary operator
    long getHourlyRate() {

        return vehicle.type.equalsIgnoreCase("Bike") ? 2000 :
               vehicle.type.equalsIgnoreCase("Car") ? 5000 : 3000;
    }

    // Calculate additional services
    long getExtraFee() {

        long fee = 0;

        if ((extras & VALET) != 0)
            fee += 1000;

        if ((extras & COVERED) != 0)
            fee += 500;

        if ((extras & EV_CHARGING) != 0)
            fee += 1500;

        return fee;
    }

    // Calculate using hours
    long calculateFee(int hours) {

        return calculateFee((long) hours * 60);
    }

    // Calculate using minutes
    long calculateFee(long minutes) {

        if (minutes <= 0)
            return getExtraFee();

        long hours = (minutes + 59) / 60;

        return hours * getHourlyRate() + getExtraFee();
    }

    // Calculate using entry and exit time
    long calculateFee(long entryTime, long exitTime) {

        long minutes = (exitTime - entryTime + 59999) / 60000;

        return calculateFee(minutes);
    }

    // Calculate with discount code
    long calculateFee(long minutes, String code) {

        long fee = calculateFee(minutes);

        if ("PARK10".equalsIgnoreCase(code))
            fee = (fee * 90 + 50) / 100;

        return fee;
    }

    public static void main(String[] args) {

        Vehicle v1 = new Vehicle("TN01AB1234");
        Vehicle v2 = new Vehicle("TN02CD5678", "Bike");
        Vehicle v3 = new Vehicle("TN03EF1111", "Car", "Gokul");
        Vehicle v4 = new Vehicle("TN04GH2222", "EV");
        Vehicle v5 = new Vehicle(v3);

        ParkingTicket p1 = new ParkingTicket(v1, VALET);
        ParkingTicket p2 = new ParkingTicket(v2, COVERED);
        ParkingTicket p3 = new ParkingTicket(v3, VALET | COVERED);
        ParkingTicket p4 = new ParkingTicket(v4, EV_CHARGING);
        ParkingTicket p5 = new ParkingTicket(v5, 0);

        System.out.println("Vehicle 1: " + p1.calculateFee(2));
        System.out.println("Vehicle 2: " + p2.calculateFee(90L));
        System.out.println("Vehicle 3: " + p3.calculateFee(180L));
        System.out.println("Vehicle 4: " + p4.calculateFee(100L, "PARK10"));

        // Entry and exit timestamps in milliseconds
        System.out.println("Vehicle 5: "
                + p5.calculateFee(1000000L, 1180000L));
    }
}