import java.util.*;
// Given an array of non-negative integers representing the amount of money of each house, 
// determine the maximum amount of money you can rob tonight without alerting the police (i.e., without robbing two adjacent houses).
public class HouseRobber {
    public static int maxSum(int[] arr) {
        int incl = arr[0];
        int excl = 0;

        for (int i = 1; i < arr.length; i++) {
            int newExcl = Math.max(incl, excl);
            incl = excl + arr[i];
            excl = newExcl;
        }
        return Math.max(incl, excl);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        System.out.println(maxSum(arr));
        sc.close();
    }
}
