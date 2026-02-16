import java.util.Scanner;

public class productfun {
    public static int calculateProduct(int a,int b)
    {
        int product = a*b;
        return product;
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("enter the value of a : ");
        int a = scanner.nextInt();
         System.out.print("enter the value of b : ");
        int b = scanner.nextInt();
        int Product = calculateProduct(a, b);
        System.out.println("the Product is : "+Product);
    }
    
}
