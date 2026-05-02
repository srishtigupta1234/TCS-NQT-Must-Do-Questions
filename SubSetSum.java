// Given an array of integers and a target sum, determine if there is a subset of the array that sums up to the target.
public class SubSetSum {
    public static boolean subSetSum( int[] arr, int target){
        int n = arr.length;
        boolean[][] dp = new boolean[n+1][target+1];
        for(int i = 0; i<=n; i++){
            dp[i][0] = true;
        }
        for(int i = 1; i<n; i++){
            for(int j = 1; j<=target; j++){
                if(arr[i-1]>j){
                    dp[i][j] = dp[i-1][j];
                }else{
                    dp[i][j] = dp[i-1][j] || dp[i-1][j-arr[i-1]];
                }
            }
        }
        return dp[n][target];
    }
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5};
        int target = 5;

        System.out.println(subSetSum(arr, target));
    }
}
