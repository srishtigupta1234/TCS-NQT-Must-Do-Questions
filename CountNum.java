import java.util.*;

public class CountNum {

    public static int countNum(int n){
        if(n % 2 == 1){ // Odd → Fibonacci
            int pos = (n + 1) / 2;
            int a = 1, b = 1;

            if(pos == 1 || pos == 2) return 1;

            for(int i = 3; i <= pos; i++){
                int c = a + b;
                a = b;
                b = c;
            }
            return b;

        } else { // Even → Prime
            int pos = n / 2;
            int count = 0, num = 1;

            while(count < pos){
                num++;
                if(isPrime(num)){
                    count++;
                }
            }
            return num;
        }
    }

    public static boolean isPrime(int num) {
        if (num < 2)
            return false;
        for (int i = 2; i * i <= num; i++) {
            if (num % i == 0)
                return false;
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        System.out.println(countNum(n));
        sc.close();
    }
}