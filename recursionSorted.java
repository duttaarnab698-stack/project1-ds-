
import java.util.Scanner;

public class recursionSorted {
    public static boolean isSorted(int arr[] , int indx)
    {
        if(indx==arr.length-1)
        {
            return true;
        }
        if(arr[indx]<arr[indx+1])
        {
            return isSorted(arr, indx+1);
        }
        else
        {
            return false;
        }
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int arr [] = { 1, 5 , 5};
        System.out.println(isSorted(arr, 0));
    }
    
}
