import java.util.*;
public class TCSOgProblem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for(int i = 0; i<n; i++){
            arr[i] = sc.nextInt();
        }
        int currSum = arr[0]; int maxSum = arr[0];
        for(int i = 1; i<n; i++){
           if(arr[i]>arr[i-1]){
              currSum += arr[i];
           }
           else{
            currSum = arr[i];
           }
             maxSum = Math.max(currSum, maxSum);
        }
        System.out.println(maxSum);
    }
}
