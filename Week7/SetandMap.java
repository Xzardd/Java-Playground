package Week7;

import java.util.*;


public class SetandMap {

    public static void main(String[] args) {
        
        Set<String> set = new HashSet<>();

        set.add("Farhan");
        set.add("Raj");
        set.add("Fahad");
        set.add("Neyaz");

        System.out.println(set);
        System.out.println(set.contains("Raj"));

        Map<Integer , String> map = new HashMap<>();

        map.put(101, "Rehan");
        map.put(102, "action kamen");
        map.put(103, "Buriburi zaimon");

        System.out.println(map);
        System.out.println(map.get(102));
        System.out.println(map.containsKey(101));







    }
    
}
