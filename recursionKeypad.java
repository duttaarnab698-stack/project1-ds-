
import java.util.Scanner;

public class recursionKeypad {
    public static String [] keypad ={ "." ,"abc" , "def" , "ghi" , "jkl" , "mno" , "pqrs" , "tu" , "vwx" , "yz" };
    public  static void printComb(String str , int indx , String combination)
    {
        if( indx == str.length())
        {
            System.out.println(combination);
            return;
        }

        char currchar = str.charAt(indx);
        String mapping = keypad[currchar - '0'];
        for(int i =0 ; i<mapping.length(); i++)
        {
            printComb(str, indx+1, combination + mapping.charAt(i));
        }
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String str = "23";
        printComb(str, 0, "");
    }
    
}
