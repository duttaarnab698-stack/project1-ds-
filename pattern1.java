
import java.util.Scanner;

public class pattern1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
      System.out.print("enter the n value : ");
      int n = scanner.nextInt();
        System.out.print("enter the m value : ");
        int m = scanner.nextInt();
        for(int i = 1; i<=n; i ++ )
        {
            for(int j =1; j<=m; j++)
            {
                System.out.print("*");
            }
            System.out.println(" ");
        }
        
    }
    
}
