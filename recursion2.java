
import java.util.Scanner;

public class recursion2 {
    public static void printNumber(int n)
    {

        if (n==6)
        {
            return;
        }
        System.out.println(n);
        printNumber(n+1);
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = 1;
        printNumber(n);
    }
    
}
