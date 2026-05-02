import java.util.*;
//Element May not be contiguous so this approach is valid otherwise we can also use kadane's algorithm
public class MaximumSubsetSumK {

    static int maxSum = 0;

    public static void solve(int[] arr, int index, int sum, int maxSum) {

        if(sum > maxSum) return;

        maxSum = Math.max(maxSum, sum);

        for(int i = index; i < arr.length; i++){
            solve(arr, i + 1, sum + arr[i], maxSum);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int[] arr = new int[n];
        for(int i = 0; i < n; i++){
            arr[i] = sc.nextInt();
        }

        solve(arr, 0, 0, 0);

        System.out.println(maxSum);
    }
}