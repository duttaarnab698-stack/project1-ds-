
import java.util.Scanner;

public class oddsumfun {
    public static int calculateOddSum(int n)
    {
        int sum =0;
        for(int i=1;i<=n;i++)
        {
            if(i%2!=0)
            {
                sum=sum+i;
            }
        }
        return sum ;
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("enter the number : ");
        int number = scanner.nextInt();
        int sum = calculateOddSum(number);
        System.out.println("the sum is : "+ sum);

    }
    
}
