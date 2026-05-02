import java.util.*;
public class PallindromeNo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int rev = 0;
        int og = n;
        while(n>0){
          int digit = n%10;
          rev = rev * 10 + digit;
          n = n/10;
        }

        if(og==rev){
            System.out.println("Pallindrome Found");
        }
        else{
            System.out.println("Not Found");
        }
    }
    
}
