package in_build;
import java.util.*;
import java.util.function.BiFunction;
import java.util.function.Function;


public class Bi_Function { // takes two arguments and produce one result

    public static BiFunction<Integer,Integer,Integer> addFunction = (a, b) -> a+b; // addFunction = Integer::sum;
    public static BiFunction<Integer,Integer,Integer> subFunction = (a,b)-> a-b;

    //chaining


    public static void main(String[] args) {
        System.out.println(addFunction.apply(10 , 20));
        System.out.println(subFunction.apply(10,3));

        Function<Integer,Integer> multiplyBy2 = x -> x * 2;
        BiFunction<Integer,Integer,Integer> combineFunction =
                addFunction.andThen(multiplyBy2);

        System.out.println(combineFunction.apply(10,2));


    }
}
