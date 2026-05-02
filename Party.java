import java.util.*;
public class Party{
    public static int CountNoOfGuests(int[] entry, int[] exit , int n){
        int guest = entry[0]-exit[0]; int max = guest;
        for(int i = 1; i<n; i++){
           guest += entry[i];
           guest -= exit[i];
           max = Math.max(max, guest);
        }
        return max;
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] entry = new int[n];
        for(int i = 0; i<n; i++)
        { 
            entry[i] = sc.nextInt();
        }
        int[] exit = new int[n];
        for(int i = 0; i<n; i++){
            exit[i] = sc.nextInt();
        }
        System.out.println(CountNoOfGuests(entry, exit , n));
        sc.close();
    }
}