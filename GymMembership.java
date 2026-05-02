import java.util.*;
public class GymMembership {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int month = sc.nextInt();
        Map<Integer,Integer> mp = new HashMap<>();
        mp.put(1,2000);
        mp.put(3,5000);
        mp.put(6,9000);
        mp.put(9,12000);
        mp.put(12,15000);

        if(mp.containsKey(month)){
            System.out.println(mp.get(month));
        }else{
            System.out.println("Error");
        }
        sc.close();
    }
}
