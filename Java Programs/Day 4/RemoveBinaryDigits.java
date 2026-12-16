import java.util.Scanner;
public class RemoveBinaryDigits {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int[] arr = new int[N];
        for (int i = 0; i < N; i++) {
            arr[i] = sc.nextInt();
        }
        int spikes = sc.nextInt();
        for (int i = 0; i < N; i++) {
            int result = arr[i] >> spikes;
            System.out.print(result + " ");
        }
        sc.close();
    }
}
