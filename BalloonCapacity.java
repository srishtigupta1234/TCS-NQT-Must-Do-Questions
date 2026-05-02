import java.util.*;
public class BalloonCapacity {
    public static int Calculate(int n, int[] arr, int maxWeight){
       int count = 0; int sum = 0;
       for(int i = 0; i<n; i++){
          if(sum+arr[i] <= maxWeight){
            sum+=arr[i]; 
            count++;
          }
       }
       return count;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] weight = new int[n];
        for(int i = 0; i<n; i++){
            weight[i] = sc.nextInt();
        }
        int maxWeight = sc.nextInt();
        int ans = Calculate(n, weight, maxWeight);
        System.out.println(ans);
        sc.close();
    }
}
