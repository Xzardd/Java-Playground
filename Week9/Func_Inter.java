package Week9;

import java.util.*;
import java.util.function.*;

public class Func_Inter {

    // Types of Functional Interface
    /*
     * Function
     * Consumer
     * Supplier
     * Predicate
     */

    public static void main(String[] args) {

        // Function<T,R> uses apply method
         Function<Integer, Integer> square = x -> x * x;

         System.out.println(square.apply(5));

        // Consumer<X> -> void it only consumes works on accept

        // Consumer<Integer> print = x -> System.out.println(x);

        // print.accept(7);

        //Supplier takes no input but gives ouput, uses get()

        // Supplier<Double> random = () -> Math.random();

        // System.out.println(random.get());

        //Predicate true or false T -> boolean uses test

        // Predicate<Integer> checker = (x) -> (x%2 == 0);

        // System.out.println(checker.test(8));

        //Method Reference

        List<Integer> list = new ArrayList<>(List.of(1,2,3,4,5,6,7,8));

        // list.forEach(x -> System.out.println(x));

        list.forEach(System.out::println);
        

    }

}
