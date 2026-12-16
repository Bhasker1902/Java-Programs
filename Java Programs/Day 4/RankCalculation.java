import java.util.Scanner;
public class RankCalculation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] rank = new int[n];
        for (int i = 0; i < n; i++) {
            rank[i] = sc.nextInt();
        }
        int minRank = rank[0];
        int count = 0;
        for (int i = 1; i < n; i++) {
            if (rank[i] < minRank) {
                count++;
                minRank = rank[i];
            }
        }
        System.out.println(count);
        sc.close();
    }
}
