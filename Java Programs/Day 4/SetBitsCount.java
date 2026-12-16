import java.util.Scanner;
public class SetBitsCount {
    public static void main(String[] args) 
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int k = sc.nextInt();
        int count = 0;
        for (int i = 1; i < n; i++) {
            int num = i;
            int bits = 0;
            while (num > 0) {
                if ((num & 1) == 1) {
                    bits++;
                }
                num = num >> 1;
            }
            if (bits == k) {
                count++;
            }
        }
        System.out.println(count);
        sc.close();
    }
}
