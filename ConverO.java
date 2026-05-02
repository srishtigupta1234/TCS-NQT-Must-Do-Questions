import java.util.*;
public class ConverO{
    
    public static int convertOperation( int n){
       int result = 0;
        while (n > 0) {
            int bit = n & 1;        // get last bit
            result = (result << 1) | bit; // shift left and add bit
            n = n >> 1;             // move to next bit
        }
        return result;    
    }
    public static void main(String [] args){
       Scanner sc = new Scanner(System.in);
       int n = sc.nextInt();
       int ans = convertOperation(n);
       System.out.println(ans);
       sc.close();
    }
}