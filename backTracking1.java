
import java.util.Scanner;

public class backTracking1 {
    public static void printPerm(String str , String perm , int indx)
    {
        if(str.length() ==0)
        {
            System.out.println(perm);
            return;
        }
        for(int i =0; i<str.length(); i++ )
        {
            char currchar = str.charAt(i);
            String newstr = str.substring(0,i) + str.substring(i+1);
           
            printPerm(newstr,  perm +currchar, indx+1);
        }
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String str = "ABC";
        printPerm(str, "", 0);
    }
    
}
