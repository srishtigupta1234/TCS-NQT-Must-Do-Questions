import java.util.*;
public class Merge2Arrays {
    public static int[] merge(int m,int[] arr,int n, int[] arr2){
        int[] merged = new int[m+n];
        int i = 0; int j = 0; int k = 0;
          while(i < m && j < n){
            if(arr[i] < arr2[j]){
                merged[k++] = arr[i++];
            }
            else{
                merged[k++] = arr2[j++];
            }
        }
         while(i<m){
                merged[k++] = arr[i++];
            }
        while(j<n){
                merged[k++] = arr2[j++];
            }
            return merged;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int m = sc.nextInt();
        int[] arr = new int[m];
        for(int i = 0; i<m; i++){
           arr[i] = sc.nextInt();
        }
        int n = sc.nextInt();
        int[] arr2 = new int[n];
        for(int i = 0; i<n; i++){
           arr2[i] = sc.nextInt();
        }
        int[] merged = merge(m, arr, n, arr2);
        for(int a : merged){
           System.out.print(a+" ");
        }
    }
}
