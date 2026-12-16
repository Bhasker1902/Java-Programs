import java.util.Arrays;

public class FirstPacket {
    static int firstDiffIndex(byte[] primary, byte[] replica) {
        return Arrays.mismatch(primary, replica);
    }

    public static void main(String[] args) {
        byte[] a = {10, 20, 30, 40};
        byte[] b = {10, 20, 99, 40};
        byte[] c = {10, 20, 30, 40};
        byte[] d = {10, 20};

        System.out.println(firstDiffIndex(a, b));
        System.out.println(firstDiffIndex(a, c));
        System.out.println(firstDiffIndex(a, d));
    }
}
