package Week8;

import java.util.*;

public class Maps {

    public static void main(String[] args) {

        Map<Integer, String> map = new HashMap<>();

        map.put(101, "Rehu");
        map.put(102, "Macchi");
        map.put(103, "water");

        map.size();
        map.isEmpty();

        // System.out.println(map.containsKey(101));
        // System.out.println(map.containsValue("Rehu"));

        // System.out.println(map.get(101));  //if no key found null is output

        // Map<Integer, String> map2 = new HashMap<>();


        // map2.putAll(map);
        // System.out.println(map2);

        // map.clear();

        Set<Map.Entry<Integer, String>> entries = map.entrySet();

        System.out.println(entries);

        System.out.println(map.getOrDefault(105, "NotFound")); //Good approach for production

        System.out.println(map.putIfAbsent(103, "Farhan")); //If not present teh put if not stay on hold


        //hashTable - legacy code
        //identity hash map - specific use case in graph algorithms

        //concurrent hashmap - very fast and mostly used in thread safe environment

        









        

    }
    
}
