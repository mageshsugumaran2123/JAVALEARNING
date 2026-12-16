import java.util.Arrays;
import java.util.List;

public class MutationGuardrail {

    public static List<String> resetShiftRoster(
            String[] roster, String defaultRole) {

        Arrays.fill(roster, defaultRole);

        return Arrays.asList(roster);
    }

    public static void main(String[] args) {

        String[] roster = {"Manager", "Developer", "Tester"};

        List<String> list =
            resetShiftRoster(roster, "OPEN");

        System.out.println("After Reset: " + list);

        list.set(1, "Admin");

        System.out.println("After Modification: " +
            Arrays.toString(roster));

        try {
            list.add("New Employee");
        }
        catch (UnsupportedOperationException e) {
            System.out.println("Add operation is not allowed!");
        }
    }
}