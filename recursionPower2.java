
import java.util.Scanner;

public class recursionPower2 {
    public static int calpower(int x , int n)
    {
        if(n==0)
        {
            return 1 ;
        }
        if(x==0)
        {
            return 0;
        }
       if(n%2==0)
       {
        return  calpower(x, n/2) * calpower(x, n/2);
       }
       else{
        return  calpower(x, n/2) * calpower(x, n/2) * x ;
       }
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("enter the value of x : ");
        int x = scanner.nextInt();
         System.out.println("enter the value of n : ");
        int n = scanner.nextInt();
        int ans = calpower(x, n);
        System.out.print("the "+x+ "^"+n+ " is: "+ans);

    }
    
}
