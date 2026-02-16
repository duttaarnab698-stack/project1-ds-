
import java.util.Scanner;

public class recursionpower {
    public static int calpower(int x , int n)
    {
        if(n==0)
        {
            return 1 ;
        }
        if(x==0)
        {
            return 0 ;
        }
        int xpowrnm1 = calpower(x, n-1);
        int xpowrn = x * xpowrnm1;
        return xpowrn;
    }
    public static void main(String[] args) {
        Scanner scanner = new  Scanner(System.in);
        System.out.println("enter the vale of x : ");
        int x = scanner.nextInt();
        System.out.println("enter the value of n : ");
        int n = scanner.nextInt();
        int ans = calpower(x, n);
        System.out.print("the "+x+ "^"+n+ " is: "+ans);

    }
    
}
