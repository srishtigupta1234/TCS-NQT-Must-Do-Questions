import java.util.*;
public class RemoveDuplicates {
    public static void removeUsingHashSet(int[] arr, int n){
       HashSet<Integer> set = new HashSet<>(); 
       for(int i = 0; i<n; i++){
           set.add(arr[i]);
       }
       System.out.println(set);
    }
    public static int remove(int[] arr, int n){

        for (int i = 0; i < n; i++) {

            for(int j = i + 1; j < n; j++){

              if(arr[i] == arr[j]){
                for(int k = j; k<n-1; k++){
                    arr[k] = arr[k+1];
                }
                n--;
                j--;
              }
            }
        }

        return n;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int m = sc.nextInt();
        int[] arr = new int[m];

        for(int i = 0; i < m; i++){
            arr[i] = sc.nextInt();
        }

        int newSize = remove(arr, m);
        //removeUsingHashSet(arr, m);
        for (int i = 0; i < newSize; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}