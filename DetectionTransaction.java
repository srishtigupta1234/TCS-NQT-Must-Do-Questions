import java.util.*;

public class DetectionTransaction {

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        Map<String, Integer> map = new HashMap<>();
        boolean found = false;

        int n = sc.nextInt();

        for(int i = 0; i < n; i++){
            String sender = sc.next();
            String receiver = sc.next();
            int amount = sc.nextInt();
            int time = sc.nextInt();

            String key = sender + "_" + receiver + "_" + amount;

            if(map.containsKey(key)){
                int lastTime = map.get(key);

                if(time - lastTime <= 60){
                    System.out.println("Detected " +sender + " " + receiver + " " + amount + " " + time);
                    found = true;
                }
            }

            map.put(key, time);
        }

        if(!found){
            System.out.println("No Fraud Transactions");
        }
    }
}