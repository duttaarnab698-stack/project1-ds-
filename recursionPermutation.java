import java.util.Scanner;

public class recursionPermutation {
    public static  void printPerm( String str , String permutattion)
    {
        if(str.length() == 0)
        {
            System.out.println(permutattion);
            return;
        }
        for(int i = 0; i<str.length() ; i++)
        {
            char currchar = str.charAt(i);
            //"abc" -= "ab"
            String newstr = str.substring(0 , i) + str.substring(i+1);
            printPerm(newstr, permutattion+currchar);
        }
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String str = "abcd";
        printPerm(str, "");
        
    }
    
}
