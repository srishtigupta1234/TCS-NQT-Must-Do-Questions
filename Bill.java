import java.util.*;
public class Bill{
    public static int Billing(int n){
        int discount = 0;
        if(n <= 1000){
           discount = (n*5)/100;
           n = n-discount;
        }
       else if(n > 1000 && n < 5000){
           discount = (n*10)/100;
           n = n-discount;

        }
        else{
            discount = (n*15)/100;
           n = n-discount;

        }
       return n;
    }
       public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        System.out.println(Billing(n));
        sc.close();
    }

}