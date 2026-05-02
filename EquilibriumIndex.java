
import java.util.Scanner;
//Equilibrium Index is an index such that the sum of elements at lower indexes is equal to the sum of elements at higher indexes.
public class EquilibriumIndex {
    public static int find(int[] arr, int n){
        int total = 0;
      for(int  a: arr){
        total+=a;
      }
      int left = 0;
      for(int i = 0; i<n; i++){
        total -= arr[i];
        if(total  == left){
            return i;
        }
        left = left + arr[i];

      }
      return -1;
    }
    public static void main(String[] args){
       Scanner sc = new Scanner(System.in);
       int n = sc.nextInt();
       int[] arr = new int[n];
       for(int i = 0; i<n; i++){
        arr[i] = sc.nextInt();
       }
       System.out.println(find(arr,n));
    }
}
