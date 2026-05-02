import java.util.*;
public class Pairs{
    public static int newVersion(int[] arr, int n){
       int zeroes = 0;
       int pairs = 0;
       for(int i = 0; i<n; i++){
           switch (arr[i]) {
               case 0 -> zeroes++;
               case 1 -> pairs+=zeroes;
               default -> {
                   return -1;
               }
           }
       }
       return pairs;
    }
    public static int countPairs(int[] arr , int n){
       int count = 0;
       for(int i = 0; i<n; i++){
          for(int j = 0; j<n; j++){
              if(arr[i] > n){
                  return -1;
              }
              if(arr[i] == 0 && arr[j] == 1 && i<j){
                 count++;
              }
          }
       }
       return count;
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] num = new int[n];
        for(int i = 0; i<n; i++){
            num[i] = sc.nextInt();
        }
        System.out.println(countPairs(num, n));
        sc.close();
    }


}