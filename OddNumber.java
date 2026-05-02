import java.util.*;
public class OddNumber{
    public static int countOdds(int[] num , int n){
        int result = 0;
        for(int i = 0; i<n; i++){
            result ^= num[i];
        }
        return result;
    }
    public static void main(String[] args){
       Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] num = new int[n];
        for(int i = 0; i<n; i++){
            num[i] = sc.nextInt();
        }
        System.out.println(countOdds(num, n));
        sc.close();

    }
}