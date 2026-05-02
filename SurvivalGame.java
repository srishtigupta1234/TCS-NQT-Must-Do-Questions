import java.util.*;

public class SurvivalGame {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        long sum = 0;
        long max = Long.MIN_VALUE;

        for(int i = 0; i < n; i++){
            long x = sc.nextLong();
            sum += x;
            max = Math.max(max, x);
        }

        long result = 2 * max - sum;

        System.out.println(result);
        sc.close();
    }
}