public class ThirdLargest {
    public static void main(String[] args) {
        int[] a = new int[10];
        a[0] = 10;
        a[1] = 20;
        a[2] = 30;
        a[3] = 40;
        a[4] = 50;
        int first = Integer.MIN_VALUE;
        int second = Integer.MIN_VALUE;
        int third = Integer.MIN_VALUE;
        for (int i = 0; i < a.length; i++) {
            if (a[i] > first) {
                third = second;
                second = first;
                first = a[i];
            }
            else if (a[i] > second && a[i] != first) {
                third = second;
                second = a[i];
            }
            else if (a[i] > third && a[i] != first && a[i] != second) {
                third = a[i];
            }
        }
        if (third == Integer.MIN_VALUE) {
            System.out.println("Third largest element does not exist");
        }
        else {
            System.out.println(third);
        }
    }
}