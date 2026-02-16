
import java.util.Scanner;

public class recursion1 {
    public static void printNumber(int n)
    {
        if(n==0)
        {
            return;
        }

        System.out.print(n+" ");
        printNumber(n-1);
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        int n = 5 ; 

        printNumber(n);
    }
    
}
