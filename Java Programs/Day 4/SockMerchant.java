import java.util.Scanner;
public class SockMerchant 
{
    public static void main(String[] args) 
{
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of socks: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter sock colors:");
        for (int i = 0; i < n; i++) 
	{
            arr[i] = sc.nextInt();
        }
        int[] count = new int[101];
        for (int i = 0; i < n; i++) 
	{
            count[arr[i]]++;
        }
        int pairs = 0;
        for (int i = 1; i <= 100; i++) {
            pairs = pairs + count[i] / 2;
        }
        System.out.println("Total pairs: " + pairs);
        sc.close();
    }
}
