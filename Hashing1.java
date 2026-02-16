import java.util.HashSet;
import java.util.Iterator;
public class Hashing1 {
    public static void main(String[] args) {
        
        // create

        HashSet<Integer> set = new HashSet<>();

        //Insert

        set.add(1);
        set.add(2);
        set.add(3);
        set.add(1);

        System.out.println(set);

        //itaretar

        Iterator it = set.iterator();

        while (it.hasNext()) {
           System.out.println(it.next());
            
        }
        //hasNext ; next

        //size

         System.out.println("size of set is "+ set.size());

        //search - contains

        if(set.contains(1)) {
            System.out.println("set contains 1");
        }

        if(!set.contains(6)) {
            System.out.println("does not contain");
        }

        //delete

        set.remove(1);
        if(!set.contains(1)) {
            System.out.println("we delete 1");
        }

       



        

    }
    
}
