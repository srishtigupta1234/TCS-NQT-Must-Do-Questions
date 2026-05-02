
import java.util.*;

public class CountVowels {
    public static int count(String str) {
        int ans = 0;
        char[] arr = str.toCharArray();
        for (char a : arr) {
            // if (a == 'a' || a == 'e' || a == 'i' || a == 'o' || a == 'u' ||  a == 'A' || a == 'E' || a == 'I' || a == 'O' || a == 'U') {
            //     ans++;
            // }
            if("aeiouAEIOU".indexOf(a) != -1){
                ans++;
            }
        }
        return ans;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.next();
        int ans = count(str);
        System.out.println(ans);
        sc.close();
    }
}
