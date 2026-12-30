abstract class Device {

    final int deviceId;

    Device(int deviceId) {
        this.deviceId = deviceId;
    }

    abstract void switchOn();

    void switchOff() {
        System.out.println("Device switched OFF");
    }

    void identify() {
        System.out.println("Device ID: " + deviceId);
    }
}

class Light extends Device {

    Light(int id) {
        super(id);
    }

    @Override
    void switchOn() {
        System.out.println("Light is glowing");
    }
}

class Fan extends Device {

    Fan(int id) {
        super(id);
    }

    @Override
    void switchOn() {
        System.out.println("Fan is rotating");
    }
}

class AC extends Device {

    AC(int id) {
        super(id);
    }

    @Override
    void switchOn() {
        System.out.println("AC is cooling");
    }
}

public class smarthome {
    public static void main(String[] args) {

        Device[] devices = {
            new Light(101),
            new Fan(102),
            new AC(103)
        };

        for (Device d : devices) {
            d.identify();
            d.switchOn();
            d.switchOff();
        }
    }
}