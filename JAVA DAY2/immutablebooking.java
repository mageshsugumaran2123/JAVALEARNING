
class Booking {

    private final String guestName;
    private final int roomNumber;
    private final String[] services;

    // Constructor
    Booking(String guestName, int roomNumber, String[] services) {

        this.guestName = guestName;
        this.roomNumber = roomNumber;

        // Defensive copy
        this.services = services.clone();
    }

    // Copy constructor
    Booking(Booking b) {

        this(b.guestName, b.roomNumber, b.services);
    }

    // Getter returns a copy
    public String[] getServices() {

        return services.clone();
    }

    void display() {

        System.out.println("Guest: " + guestName);
        System.out.println("Room: " + roomNumber);

        System.out.print("Services: ");

        for (String s : services) {
            System.out.print(s + " ");
        }

        System.out.println("\n");
    }

    public static void main(String[] args) {

        String[] arr = {"Spa", "Breakfast", "Swimming"};

        Booking b1 = new Booking("Gokul", 101, arr);

        System.out.println("Original Booking:");
        b1.display();

        // Change original array
        arr[0] = "Changed";

        System.out.println("After changing original array:");
        b1.display();

        // Change getter array
        String[] temp = b1.getServices();
        temp[1] = "Changed Again";

        System.out.println("After changing getter array:");
        b1.display();

        // Copy constructor
        Booking b2 = new Booking(b1);

        System.out.println("Copied Booking:");
        b2.display();
    }
}