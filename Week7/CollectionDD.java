package Week7;

import java.util.*;

public class CollectionDD {

    public static void main(String[] args) {

        ArrayList<Integer> c = new ArrayList<>();

        c.add(10);
        c.add(20);
        c.add(30);
        c.add(40);
        c.add(50);

        System.out.println(c);

        c.set(2, 35);
        c.remove(Integer.valueOf(50));
        System.out.println(c);
        
    }
    
}
