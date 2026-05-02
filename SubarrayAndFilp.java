public class SubarrayAndFilp {
    public static void main(String[] args) {
        int[] arr = {2, -3, -1, 5, -4};
        int totalSum = 0;
        for(int a : arr){
            totalSum+=a;
        }
        int[] temp = new int[arr.length];
        for(int i = 0; i<arr.length; i++){
            temp[i] = -arr[i];
        }
        int currSum = temp[0]; int maxCurr = temp[0];
        for(int i = 0; i<arr.length; i++){
            currSum = Math.max(temp[i], currSum+temp[i]);
            maxCurr = Math.max(currSum, maxCurr);
        }
        int res = totalSum + 2*maxCurr;
        System.out.println(res);
    }
}
