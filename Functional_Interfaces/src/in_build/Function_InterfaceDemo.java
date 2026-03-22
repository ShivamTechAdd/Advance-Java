package in_build;
import java.util.function.Function;

public class Function_InterfaceDemo {

    public static Function<Integer,Integer> addFunction = (a)-> a+3; //in build interface with one parameter and return Integer
    public static  Function<Integer,Integer> subFunction = (a)-> Math.abs(a-1);

    // chaining of Function .

    public static Function<Integer,Integer> combinedFunction =
            addFunction.andThen(subFunction);

        public static void main(String[] args) {
            System.out.println(addFunction.apply(10));
            System.out.println(subFunction.apply(10));

            System.out.println();

            System.out.println(combinedFunction.apply(10)); //first add and then subtract 10+3 and then 13-1 ->12 //chaining.


    }
}
