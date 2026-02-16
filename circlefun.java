
import java.util.Scanner;

public class circlefun {
    public static double printCircumference(double r)
    {
        double c = 2*Math.PI*r;
        return c;
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("enter the radius : ");
        double radius = scanner.nextDouble();
        double Circumference = printCircumference(radius);
        System.out.print("the Circumference is "+Circumference);
    }
    
}
