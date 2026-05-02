import java.util.*;
public class Main{
    public static int BalanceString(String str){
        int count = 0;
        char[] arr = str.toCharArray();
        for(char c: arr){
            if(c=='*'){
                count++;
            }
            else if(c=='#'){
                count--;
            }
        }
        return count;
    }
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        String str = sc.next();
        int ans = BalanceString(str);
        System.out.println(ans);
        sc.close();
    }
} 