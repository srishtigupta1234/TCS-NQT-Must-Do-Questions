import java.util.*;
public class TicketPriceAnalysis {
    public static double CalculateAverage(int n, int[] nums){
       int count = 0; int sum=0;
       for(int i = 0; i<n; i++){
        if(nums[i]%2!=0){
          sum+=nums[i];
          count++;
        }
       }
       return (double)sum/count;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] tickets = new int[n];
        for(int i = 0; i<n; i++){
            tickets[i] = sc.nextInt();
        }
        double ans = CalculateAverage(n, tickets);
        System.out.println(ans);
        sc.close();
    }
}
