import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
public class LeadersInAnArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int[] arr = new int[n];
        for(int i = 0; i < n; i++){
            arr[i] = sc.nextInt();
        }

        int max = arr[n-1];
        List<Integer> ls = new ArrayList<>();
        ls.add(0,max);
        for(int i = n-2; i>=0; i--){
            if(arr[i]>max){
                max = arr[i];
                ls.add(0,max);
            }
        }
        //   Collections.reverse(ls);   // reverse list

        System.out.println(ls);
    }
}
