abstract class Patient {

    final int patientId;
    String name;

    Patient(int patientId, String name) {
        this.patientId = patientId;
        this.name = name;
    }

    abstract double calculateCharge();

    void display() {
        System.out.println("Patient ID: " + patientId);
        System.out.println("Name: " + name);
        System.out.println("Charge: " + calculateCharge());
    }
}

class Inpatient extends Patient {

    Inpatient(int id, String name) {
        super(id, name);
    }

    @Override
    double calculateCharge() {
        return 2000 * 3 + 1000;
    }
}

class Outpatient extends Patient {

    Outpatient(int id, String name) {
        super(id, name);
    }

    @Override
    double calculateCharge() {
        return 500 + 200;
    }
}

public class hospitalTest {
    public static void main(String[] args) {

        Patient p1 = new Inpatient(101, "Arun");
        Patient p2 = new Outpatient(102, "Kumar");

        p1.display();
        p2.display();
    }
}