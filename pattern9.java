
import java.util.Scanner;

public class pattern9 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("enter the value of n : ");
        int n = scanner.nextInt();
        for(int i =1;i<=n ;i++)
        {
          for(int j=1 ; j<=i;j++)
          {
            int sum = i +j;
            if(sum%2==0)
            {
                System.out.print("1 ");
            }
            else{
                System.out.print("0 ");
            }
          }
          System.out.println();
            
        }
    }
    
}
