package Week7;
import java.util.*;
public class CollectionDD {
    public static void main(String[] args) {

        Collection<Integer> c = new LinkedList<>();

        c.add(10);
        c.add(20);
        c.add(30);

        // System.out.println(c.size());

        // System.out.println(c.isEmpty());

        // System.out.println(c.contains(20));

        // boolean b = c.add(40);
        // System.out.println(b);

        // System.out.println(c.remove(20));

        c.addAll(List.of(1,2,3,4,5));
        System.out.println(c);


        
    }
    
}
