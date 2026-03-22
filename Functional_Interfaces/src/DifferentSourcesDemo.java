import java.util.Arrays;
import java.util.List;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class DifferentSourcesDemo {
    /*
        from collections: eg. collection.stream();
        from Arrays : eg. Arrays.stream(array);
        from Specifier Values: eg.Stream.of("a","b");
        from Functions: eg. Stream.iterate(0,n->n+2).
        from files: eg. Files.lines(path).
        Empty Stream:eg. Stream.empty().
   */
    public static void main(String[] args) {
        List<Integer> noumber = Arrays.asList(1,2,3,4,5,6,7,8,10,11,12);
        Stream<Integer> integerStream = noumber.stream();
        integerStream.forEach(System.out::println);

        int[] arr={1,2,3,4};
        IntStream arrayStream= Arrays.stream(arr);
        arrayStream.forEach(System.out::println);

        Stream<String> stringStream=Stream.of("Adarsh","Shivam");
        stringStream.forEach(name -> System.out.println(name));

//        Stream<Integer> functionStream=Stream.iterate(0,n->n+2);
//        functionStream.forEach(System.out::println);

    }
}
