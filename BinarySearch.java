import java.util.Scanner;

public class BinarySearch {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for(int i = 0; i<n; i++){
            arr[i] = sc.nextInt();
        }
        int low = 0;
        int high = arr.length-1;
        int key  = sc.nextInt();
        boolean found = false;
        while(low<=high){
            int mid = low+(high-low)/2;
            if(arr[mid] == key){
                System.out.println("Found");
                found = true;
                break;
            }
            else if(arr[mid]>key){
               high = mid-1;
            }else{
                low = mid+1;
            }
        }
        if(!found) System.out.println("Not found");
    }
}
