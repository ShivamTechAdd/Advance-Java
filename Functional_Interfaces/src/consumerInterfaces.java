import java.util.function.BiConsumer;
import java.util.function.Consumer;
import java.util.*;

// Consumer Interface takes argument but do not return.
public class consumerInterfaces {
    public static void main(String[] args) {
        Consumer<String> cons1 = (str) -> System.out.println(str);
        cons1.accept("Hello");

        Consumer<String> cons2 = System.out::println;

        // example
        // cons2.accept("Adarsh");
        List<Integer> ls = Arrays.asList(1,2,3,4,5);
        Consumer<Integer> cons3 = n -> System.out.println("The Multiplied value:-"+n*2);

        ls.forEach(cons3);

        //Bi-Consumer
        BiConsumer<Integer,Integer> addConsumer = (a,b) -> System.out.println(a+b);
        addConsumer.accept(10,30);

    }
}















