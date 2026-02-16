
import java.util.Scanner;

public class function {
    public static void printMyName(String name)
    {
        System.out.print(name);
        return;
    }
    public static void main(String[] args) {
        Scanner scanner= new Scanner(System.in);
        String name = scanner.next();
        printMyName(name);// call function;
    }
    
}
