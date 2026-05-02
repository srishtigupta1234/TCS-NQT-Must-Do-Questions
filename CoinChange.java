// Coin Change Problem: Given an integer array coins representing coins of different denominations and an integer amount representing a total amount of money, return the number of combinations that make up that amount. If that amount of money cannot be made up by any combination of the coins, return 0.
public class CoinChange {
    public static int coinChange(int[] coins, int amount) {
        int[] dp = new int[amount + 1];
        dp[0] = 1;
        for( int c : coins){
            for(int i = c; i<=amount; i++){
               dp[i] += dp[i-c];
            }
        }
        return dp[amount];
    }

    public static void main(String[] args) {
        int[] coins = { 1, 2, 3 };
        int amount = 4;

        int ans = coinChange(coins, amount);
        System.out.println(ans);
    }
}
