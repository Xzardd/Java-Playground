package Week7;

 import java.util.*;

public class ListInterface {

    public static void main(String[] args) {
        
        List<Integer> li = new ArrayList<>();
        li.add(4);
        li.add(5);
        li.add(6);

        // System.out.println(li.get(1));

        // li.set(1, 1);


        // li.addAll(0, List.of(7,8,9));
        // System.out.println(li);

        ListIterator<Integer> it = li.listIterator(3);

        // while (it.hasNext()) {
        //     System.out.println(it.next());
            
        // }

          while (it.hasPrevious()) {
            System.out.println(it.previous());
            
        }



    }
    
}
