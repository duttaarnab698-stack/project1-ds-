
import java.util.Scanner;

public class avaragefun {
    public static float  calculateAvarage(float  a, float  b, float  c)
    {
        float avarage = (a+b+c)/3;
        return avarage;
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("enter the a value : ");
        float a = scanner.nextFloat();
         System.out.print("enter the b value : ");
        float b = scanner.nextFloat();
         System.out.print("enter the c value : ");
        float c = scanner.nextFloat();
        float avarage = calculateAvarage(a, b, c);
        System.out.print("the total avarage value is : "+avarage);

    }
    
}
