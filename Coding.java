import java.util.*;
// Given two strings a and b of the same length n, we need to find the minimum number of operations required to convert string a to string b. 
// In one operation, we can choose any index i (0-based) and change the character at that index in string a to any other lowercase English character. 
// However, we cannot change the character at index i in string a to the character at index i in string b.
public class Coding{
    public static int simplifyString(int n , String a , String b){
        for(int i = 0; i<n; i++){
            if(a.charAt(i)<b.charAt(i)){
                return -1;
            }
        }        
        char[] arr = a.toCharArray();   
        int count = 0;
        for(char ch = 'z'; ch>='a'; ch--){
           char minChar = 'z';
           for(int i = 0; i<n; i++){
                if (arr[i] == ch && arr[i] != b.charAt(i)) {
                    minChar = (char)Math.min(minChar, b.charAt(i));
                }
           }
           if(minChar<ch){
              count++;
              for (int i = 0; i < n; i++) {
                 if (arr[i] == ch && b.charAt(i) == minChar) {
                    arr[i] = minChar;
                 }
              }

           }
        }  
        return count;   

    }
        public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        String a = sc.next();
        String b = sc.next();
        int ans = simplifyString(n, a, b);
        System.out.println(ans);
        sc.close();
    }

}