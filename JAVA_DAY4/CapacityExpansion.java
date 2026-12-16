import java.util.Arrays;

class Event {

    String name;

    Event(String name) {
        this.name = name;
    }

    public String toString() {
        return name;
    }
}

public class CapacityExpansion {

    public static Event[] growQueue(Event[] current, int newCapacity) {

        if (newCapacity < current.length) {
            throw new IllegalArgumentException("Invalid capacity");
        }

        return Arrays.copyOf(current, newCapacity);
    }

    public static void main(String[] args) {

        Event[] events = {
            new Event("Event1"),
            new Event("Event2")
        };

        Event[] result = growQueue(events, 5);

        System.out.println(Arrays.toString(result));
    }
}