import java.util.Arrays;

public class NestedGrid {
    static boolean areSheetsEqual(Object[][] a, Object[][] b) {
        return Arrays.deepEquals(a, b);
    }

    static int sheetDigest(Object[][] grid) {
        return Arrays.deepHashCode(grid);
    }

    public static void main(String[] args) {
        Object[][] a = {
            {"Bhasker", 20, 85.5, new Object[]{"Java", 90}},
            {"Python", 95}
        };
        Object[][] b = {
            {"Bhasker", 20, 85.5, new Object[]{"Java", 90}},
            {"Python", 95}
        };

        System.out.println(areSheetsEqual(a, b));
        System.out.println(sheetDigest(a) == sheetDigest(b));
    }
}
