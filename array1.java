
import java.util.Scanner;

public class array1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("enter the size : ");
        int size = scanner.nextInt();
        int numbers[] = new int[size];
        for(int i =0;i<size;i++)
        {
            numbers[i] = scanner.nextInt();
        }
            System.out.print("find the x : ");
            int x = scanner.nextInt();
            for(int i =0 ; i<numbers.length;i++)
            {
                if(numbers[i] == x)
                {
                    System.out.print("x found at index : "+i);
                }
            }
    }
    
}
