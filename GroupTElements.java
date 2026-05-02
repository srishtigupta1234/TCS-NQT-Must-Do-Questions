import java.util.Arrays;
import java.util.Scanner;

public class GroupTElements {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        if (n <= 0) {
            System.out.println("Invalid input");
            return;
        }
        int arr[] = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        int t = sc.nextInt();
        int max = Integer.MIN_VALUE;
        Arrays.sort(arr);
        for (int i = 0; i+t-1 < n; i += t) {
          max = Math.max(max, arr[i+t-1]-arr[i]);
        }
        System.out.println(max);
    }

}
