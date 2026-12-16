import java.util.Arrays;

public class IntegrityCheck {

    public static boolean areSheetsEqual(Object[][] a, Object[][] b) {

        return Arrays.deepEquals(a, b);
    }

    public static int sheetDigest(Object[][] grid) {

        return Arrays.deepHashCode(grid);
    }

    public static void main(String[] args) {

        Object[][] sheet1 = {
            {"Bharath", 100, new Object[]{"Java", 90.5}}
        };

        Object[][] sheet2 = {
            {"Bharath", 100, new Object[]{"Java", 90.5}}
        };

        System.out.println("Equal: " +
            areSheetsEqual(sheet1, sheet2));

        System.out.println("Digest 1: " +
            sheetDigest(sheet1));

        System.out.println("Digest 2: " +
            sheetDigest(sheet2));

        System.out.println("Same Digest: " +
            (sheetDigest(sheet1) == sheetDigest(sheet2)));
    }
}