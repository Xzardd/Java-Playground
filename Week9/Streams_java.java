package Week9;

import java.util.ArrayList;
import java.util.List;

public class Streams_java {

    public static void main(String[] args) {

        ArrayList<Integer> list = new ArrayList<Integer>(List.of(5, 12, 7, 14));

        // Stream<Integer> s = list.stream();
        // s = s.filter(x -> x > 10);
        // s = s.map(x -> x * 2);
        // s.forEach(System.out::println);

        list.stream()
            .filter(x -> x > 10)
            .map(x -> x*2)
            .forEach(System.out::println);
        
        
    }
    
}
