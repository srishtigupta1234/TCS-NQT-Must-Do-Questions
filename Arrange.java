
import java.util.*;
// Given N soldiers, R ranks and E elite soldiers, we need to find the number of ways to arrange the soldiers such that no more than R soldiers of the same rank are together and the last soldier is an elite soldier.
public class Arrange{
    public static int ArrangeSoldiers(int N, int R, int E){
        int[] dp = new int[N+1];
        dp[1] = 1; 
        
        for(int i = 2; i <= N; i++){
            dp[i] = 0;
            for(int j = 1; j <= R; j++){
                if(i - j >= 1){
                    dp[i] += dp[i - j];
                }
            }
        }
        return dp[E];
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int r = sc.nextInt();
        int e = sc.nextInt();
        System.out.println(ArrangeSoldiers(n, r, e));
        sc.close();
    }

}
