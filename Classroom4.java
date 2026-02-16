import java.util.*;

public class Classroom4 {
    public static String getStar(HashMap<String,String> tick) {
        HashMap<String,String> revMap = new HashMap<>();
        for (String key : tick.keySet()) {
            // key -> key ; val -> tick.get(key)
            revMap.put(tick.get(key), key);
            
        }
        for(String key : tick.keySet()) {
            if(!revMap.containsKey(key)) {
                return key;
            }
        }
        return null;
    }
    public static void main(String[] args) {
        HashMap<String,String> tickets = new HashMap<>();
        tickets.put("Chennai", "Bengaluru");
         tickets.put("Mumbai", "Delhi");
          tickets.put("Goa", "Chennai");
           tickets.put("Delhi", "Goa");
           String start = getStar(tickets);

           while(tickets.containsKey(start)) {
            System.out.print(start+"->");
            start = tickets.get(start);
           }
           System.out.println(start);

    }
    
}
