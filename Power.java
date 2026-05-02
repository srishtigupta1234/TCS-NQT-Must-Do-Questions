public class Power {
    public static void main(String[] args) {
        // int n = 871903; int rev = 0; int digit = 0;
        // while(n>0){
        //     digit = n%10;
        //     rev = rev * 10 +digit;
        //     n = n/10;
        // }
        // System.out.println(rev);

        int a = 12;
        int b = 18;

        while(b != 0){
            int temp = b;
            b = a % b;
            a = temp;
        }

        System.out.println("GCD: " + a); // Highest common factor
    }
}
