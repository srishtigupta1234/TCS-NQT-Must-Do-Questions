import java.util.*;
public class SortBasedOnFrequency {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        String arr[] = str.split(" ");
        Map<Integer, Integer> map = new HashMap<>();
        for(String a : arr){
            int num = Integer.parseInt(a);
            map.put(num , map.getOrDefault(num, 0) + 1);
        }
        List<Integer> list = new ArrayList<>();
        for (String a : arr) {
            list.add(Integer.parseInt(a));
        }
        Collections.sort(list, (a,b)->{
            if(map.get(a)==map.get(b)){
                return a-b;
            }else{
                return map.get(b)-map.get(a);
            }
        });
        for (int num : list) {
            System.out.print(num + " ");
        }
    }
}
