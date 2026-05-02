import java.util.*;
public class CountDa{
    public static int CountSunday(int n, String day){
        String[] arr = {"mon","tue","wed","thu","fri","sat","sun"};

        int startIndex = -1;
        for(int i = 0; i < 7; i++){
            if(arr[i].equals(day.toLowerCase())){
                startIndex = i;
                break;
            }
        }

        if(startIndex == -1) return 0;

        return (n + (6 - startIndex)) / 7;
    }  
    public static void main(String [] args){
       Scanner sc = new Scanner(System.in);
       int n = sc.nextInt();
       String day = sc.next();
       int ans = CountSunday(n, day);
       System.out.println(ans);
       sc.close();
    }
}
