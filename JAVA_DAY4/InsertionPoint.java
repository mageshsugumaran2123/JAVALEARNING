import java.util.Arrays;

public class InsertionPoint {

    public static int findOrInsertionSlot(
            long[] timestamps,
            int fromIndex,
            int toIndex,
            long targetKey) {

        int result = Arrays.binarySearch(
            timestamps,
            fromIndex,
            toIndex,
            targetKey
        );

        if (result >= 0) {
            return result;
        }

        return -result - 1;
    }

    public static void main(String[] args) {

        long[] timestamps = {10, 20, 30, 40, 50, 60};

        int result1 =
            findOrInsertionSlot(timestamps, 1, 5, 30);

        int result2 =
            findOrInsertionSlot(timestamps, 1, 5, 35);

        System.out.println("Found Index: " + result1);

        System.out.println("Insertion Index: " + result2);
    }
}