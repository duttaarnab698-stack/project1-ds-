import java.util.Scanner;

public class even {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Enter the value of n: ");
        int n = scanner.nextInt();
        
        System.out.println("Even numbers from 1 to " + n + " are:");
        for (int i = 2; i <= n; i += 2) {
            System.out.println(i);
        }
        
        scanner.close();
    }
}
