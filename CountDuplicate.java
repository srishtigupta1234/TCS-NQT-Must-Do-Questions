import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
public class CountDuplicate {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        String arr[] = str.split(" ");
        int count = 0;
        Map<Integer, Integer> map = new HashMap<>();
        for( String st : arr){
            int num = Integer.parseInt(st);
            if(map.getOrDefault(num, 0)==1){
                count++;
            }
            map.put(num, map.getOrDefault(num, 0) + 1);
        }
        System.out.println(count);
        sc.close();
    }
}
