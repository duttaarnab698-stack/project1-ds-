
import java.util.Scanner;

public class recursionGusteCall {
    public static int callGautse(int n)
    {
        if(n<=1)
        {
            return 1 ;
        }
        int ways1 = callGautse(n-1);
        int ways2 = (n-1) * callGautse(n-2);
        return ways1 + ways2 ;
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n =4;
        System.out.println(callGautse(n));
    }
    
}
