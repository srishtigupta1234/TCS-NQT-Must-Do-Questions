import java.util.Scanner;

public class CalculateMarks {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int r = sc.nextInt();
        int c = sc.nextInt();
        int marks[][] = new int [r][c];
        for(int i = 0; i<r; i++){
            for(int j = 0; j<c; j++){
                marks[i][j] = sc.nextInt();
            }
        }
        int x = sc.nextInt();
        int y = sc.nextInt();
        if(x<0 || x>=r || y<0 || y>=c){
            System.out.println("Invalid input");
            return;
        }
        int sum = marks[x][0]+marks[x][1];

        System.out.println(sum);
    }
}
