
import java.util.Scanner;

public class recursionfactorial {
    public static int calcfac(int n)
    {
        if(n==1||n==0)
        {
            return 1;
        }
      int fac_nm1 =  calcfac(n-1);
      int fac_n = n* fac_nm1;
      return fac_n;

    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("enter the num : ");
        int n = scanner.nextInt();
       int ans= calcfac(n);
       System.out.println("the factorial is : "+ans);

    }
    
}
