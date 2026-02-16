
import java.util.Scanner;

public class recursionEndX {
    public static void moveAllX(String str , int indx , int count , String newString)
    {
        if(indx==str.length())
        {
            for( int i = 0 ; i<count ; i++)
            {
                newString += 'x';
            }
            System.out.println(newString);
            return;
        }
        char currchar = str.charAt(indx);
        if(currchar == 'x')
        {
            count++;
            moveAllX(str, indx+1, count, newString);
        }
        else
        {
            newString += currchar;
            moveAllX(str, indx+1, count, newString);
        }
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String str = "axbcxxd";
        moveAllX(str, 0, 0, "");
    }
    
}
