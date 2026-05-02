import java.util.*;

public class Pastry {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int ans = 0;
        int maxRem = 0;

        for(int i = 1; i<=n; i++){
            int remainder = n % i;

            if(remainder > maxRem || (remainder == maxRem && i > ans)){
                maxRem = remainder;
                ans = i;
            }
        }
        System.out.println(ans);
       // System.out.println(n/2 + 1);
        sc.close();
    }
}