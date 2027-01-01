package Week9;

import java.util.function.*;


public class Func_Composition {

    public static void main(String[] args) {

        // not good for reading
        // Function<Integer, Integer> equation = x -> ((x + 2) * 3);

        // breaking it into steps for better understanding
        // Function<Integer, Integer> add = x -> x + 2;
        // Function<Integer, Integer> multiply = x -> x * 3;

        // Function<Integer,Integer> divide = x -> x / 2;

        // using addThen to maximize efficient code writing
        // Function<Integer, Integer> ansFunc = add.andThen(multiply).andThen(divide);
        // int ans = ansFunc.apply(2);
        // System.out.println(ans);

        // andThen left to right but compose goes right to left basically reverse
        // both are used in creating pipelines for methods

        /*
         * Function<Integer, Integer> ansFuncComp =
         * add.compose(multiply).compose(divide);
         * int ansC = ansFuncComp.apply(2);
         * 
         * System.out.println(ansC);
         */

        // Now Chaining using Predicate (and or negate)
        // can be used as an alternative to conditional statements

        Predicate<Integer> isGreater = x -> x > 100;
        Predicate<Integer> isEven = x -> x % 2 == 0;

        System.out.println(isGreater.and(isEven).test(10));

        Predicate<Integer> isOdd = isEven.negate();

        System.out.println(isOdd.test(40));

        // Consumer Chaning (addThen)

        Consumer<String> printName = System.out::println;
        Consumer<String> printUpperCase = s -> System.out.println(s.toUpperCase());

        Consumer<String> pipeline = printName.andThen(printUpperCase);

        pipeline.accept("Farhan");

    }

}
