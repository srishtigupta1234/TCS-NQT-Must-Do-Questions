import java.util.Scanner;

public class SandwickCostOptimizer {

    static int ans = Integer.MAX_VALUE;

    public static int closestCost(int[] baseCosts, int[] toppingCosts, int target) {
        for(int base :baseCosts){
            // dfs(toppingCosts, 0, base,target);
            anotherOptimizer(0, base, toppingCosts, target);
        }
       return ans;
     
    }

    public static void dfs(int[] topping, int i, int cost, int target) {

        if(Math.abs(cost-target)<Math.abs(ans-target) || Math.abs(cost-target)==Math.abs(ans-target) && cost<ans){
            ans = cost;
        }
        if(i==topping.length || cost>target){
            return;
        }
        dfs(topping, i+1, cost, target);
        dfs(topping, i+1, cost+topping[i], target);
        dfs(topping, i+1, cost+2*topping[i], target);
      
    }

    public static void anotherOptimizer(int i, int cost, int[] toppingCosts, int target){
            if(Math.abs(cost-target)<Math.abs(ans-target)|| Math.abs(cost-target)==Math.abs(ans-target)&&cost<ans){
                ans = cost;
            }
            if(i==toppingCosts.length || cost>target){
                return;
            }
            for(int k = 0; k<=2; k++){
                anotherOptimizer(i+1, cost+k*toppingCosts[i], toppingCosts, target);
            }
    }
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int breadSize = sc.nextInt();
        int[] bread = new int[breadSize];
        for (int i = 0; i < breadSize; i++) {
            bread[i] = sc.nextInt();
        }

        int fillingSize = sc.nextInt();
        int[] fillings = new int[fillingSize];
        for (int i = 0; i < fillingSize; i++) {
            fillings[i] = sc.nextInt();
        }

        int target = sc.nextInt();

        int result = closestCost(bread, fillings, target);
        System.out.println(result);

        sc.close();
    }
}