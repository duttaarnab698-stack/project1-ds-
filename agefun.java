
import java.util.Scanner;

public class agefun {
    public static int calculateVoteOrNot(int age)
    {
        if(age>=18)
        {
            System.out.print("eligibale for vote "+age);
        }
        else{
            System.out.print("not eligible for vote "+age);
        }
        return age ;
    }
    public static void main(String[] args) {
        Scanner scanner = new  Scanner(System.in);
        System.out.print("enter the age ");
        int age = scanner.nextInt();
        calculateVoteOrNot(age);
       
    }
    
}
