
import java.util.Scanner;

public class pattern4 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("enter the value of n : ");
        int n = scanner.nextInt();
        for( int i =n; i>=1;i--)
        {
            for(int j=1; j<=i ; j++)
            {
               System.out.print("*"); 
            }
            System.out.println("");
        }
    }
    
}
