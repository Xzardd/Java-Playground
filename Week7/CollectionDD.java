package Week7;

import java.util.*;

public class CollectionDD {

    public static void main(String[] args) {

        // ArrayList<Integer> c = new ArrayList<>();

        // c.add(10);
        // c.add(20);
        // c.add(30);
        // c.add(40);
        // c.add(50);

        // System.out.println(c);

        // c.set(2, 35);
        // c.remove(Integer.valueOf(50));
        // System.out.println(c);


        ArrayList<Integer> traverse = new ArrayList<>();

        traverse.add(10);
        traverse.add(20);
        traverse.add(30);
        traverse.add(40);
        traverse.add(50);

        // for(int i = 0; i<traverse.size(); i++){
        //     System.out.println(traverse.get(i));
        // }

        // for(int n : traverse){     enhanced for loop
        //     System.out.println(n);
        // }

        Iterator<Integer> it = traverse.iterator();  //using iterator

        while(it.hasNext()){
           
            int n = it.next();


            if(n == 30 ){
                it.remove();
                
            }
            System.out.println(n);
            System.out.println(traverse);
        }
        
        

        
        
    }
    
}
