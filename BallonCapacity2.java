import java.util.*;
public class BallonCapacity2 {
      public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int k = sc.nextInt();
        int[] weight = new int[n];
        for(int i = 0; i<n; i++){
            weight[i] = sc.nextInt();
        }
      
        Arrays.sort(weight);
        int i = 0;
        int max = 0;
        for(int j = 0; j<n; j++){
            while(weight[j]-weight[i]>k){
                i++;
            }
            max = Math.max(max, j-i+1);
        }
        System.out.println(max);
        sc.close();
    }
}
