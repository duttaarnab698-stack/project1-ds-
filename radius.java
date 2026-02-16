import java.util.Scanner;

public class radius {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Ask the user for the radius
        System.out.print("Enter the radius of the circle: ");
        double radius = scanner.nextDouble();

        // Calculate area and circumference
        double area = Math.PI * radius * radius;
        double circumference = 2 * Math.PI * radius;

        // Output the results
        System.out.printf("Area of the circle: %f\n", area);
        System.out.printf("Circumference of the circle: %f\n", circumference);
    }
}
