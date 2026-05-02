
import java.util.Scanner;

public class SecondLargestElement {
    public static int findSecondLargest(int[] arr, int n){
       int largest = 0;
       int second = 0;
       for(int i = 0; i<n; i++){
        if(arr[i]>largest){
            second = largest;
            largest = arr[i];

        }
       else if(arr[i]>second && arr[i]!=largest){
          second = arr[i];
        }
       }
       return second;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        int ans = findSecondLargest(arr,n);
        System.out.println(ans);
    }
}
