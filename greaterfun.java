
import java.util.Scanner;

public class greaterfun {
    public static int calculategreater( int a , int b)
    {
        if(a>b)
        {
            return a;
        }
        else{
            return b ;
        }
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("enter the value of a : ");
        int a = scanner.nextInt();
        System.out.print("enter the value of b : ");
        int b = scanner.nextInt();
        int greater = calculategreater(a, b);
        System.out.println("the bigger value is : "+greater);
    }
    
}
