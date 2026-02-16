
import java.util.Scanner;

public class pattern2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("enter the value of n : ");
        int n = scanner.nextInt();
        System.out.print("enter the value of m ");
        int m = scanner.nextInt();
        for(int i =1; i<=n; i++)
        {
            for(int j =1; j<=m; j++)
            {
                if( i==1 || j==1 || i == n || j== m){
                    System.out.print("*");
                }else {
                    System.out.println("");
                }
            }
              System.out.println();   
        }
                
    }
    
}
