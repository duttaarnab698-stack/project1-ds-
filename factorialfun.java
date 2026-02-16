
import java.util.Scanner;

public class factorialfun {
    public static void printFactorial(int n){
        if(n<0)
        {
            System.out.print("invalid");
            return;
        }
        int factorial = 1;
        for( int i =n;i>=1;i--)
        {
            factorial= factorial * i;
        }
        System.out.println(factorial);
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("enter the number : ");
        int n = scanner.nextInt();
        printFactorial(n);
    }
    
}
