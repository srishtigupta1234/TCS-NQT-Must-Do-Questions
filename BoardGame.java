
import java.util.*;
public class BoardGame{
    public static int Gcd(int a , int b){
       if(b==0) return a;
       return Gcd(b, a%b);
    }
    public static int Lcm(int a , int b){
       return (a*b)/Gcd(a,b);
    }
    public static int Board(int n, int[] board){
       boolean[] vis = new boolean[n];
       int result = 1;
       for(int i = 0; i<n; i++){
          if(!vis[i]){
              int cycleSize = 0;
              int j = i;
               while(!vis[j]){
                  vis[j] = true;
                  j = board[j] - 1;
                  cycleSize++; 
               }
             result = Lcm(result, cycleSize);
          }
       }
       return result;
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] board = new int[n];

        for (int i = 0; i < n; i++) {
            board[i] = sc.nextInt();
        }

        int ans = Board(n, board);
        System.out.println(ans);
        sc.close();

    }
}

