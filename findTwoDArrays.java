
import java.util.Scanner;

public class findTwoDArrays {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("enter the rows number : ");
        int rows = scanner.nextInt();
        System.out.print("enter the cols number : ");
        int cols = scanner.nextInt();
        int numbers [][] = new int [rows] [cols];
        //input
        for(int i =0 ; i<rows ; i++)
        {
            for ( int j = 0 ; j<cols;j++)
            {
                numbers [i] [j] = scanner.nextInt();
            }
        }
            System.out.println("enter the value of x : ");
            int x =scanner.nextInt();
            for(int i =0 ; i<rows ; i++)
            {
                for (int j =0 ;j<cols;j++)
                {
                    if(numbers[i][j]==x)
                    {
                        System.out.print(" the location of x is "+i+ " ," +j);
                    }
                }
            }
    }
    
}
