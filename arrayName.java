
import java.util.Scanner;

public class arrayName {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("enter the size : ");
        int size = scanner.nextInt();
        String name[]= new String[size];
        //input
        for(int i=0;i<size;i++)
        {
            System.out.print("enter the name : ");
            name[i]=scanner.next();
        }
        //output
        for(int i =0;i<name.length;i++)
        {
             System.out.println("name " + (i+1) +" is : " + name[i]);
        }
    }
    
}
