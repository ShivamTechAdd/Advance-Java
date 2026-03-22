import javax.xml.namespace.QName;
import java.util.Arrays;
import java.util.*;
import java.util.stream.Stream;

public class StreamsDemo {
    public static void main(String[] args) {
        // Streams --> Assembly line / pipeline.
        List<String> items = Arrays.asList("Apple","Almond","Banana","Cherry","BlueBerry");
        for(String fruits:items){
            System.out.println(fruits);
        }

        System.out.println();

        //using streams
        Stream<String> stream = items.stream();
        stream.forEach((item)-> System.out.println(item));
        System.out.println();

        Stream<String> stream1 = items.stream();
        Stream<String> filterStream = stream1.filter(name -> name.startsWith("B"));
        filterStream.forEach(System.out::println); // method reference;

        System.out.println();

        //streaming
        items.stream().filter(name -> name.startsWith("A")).forEach((item) -> System.out.println(item));

        // use cases
        // 1.filtering
        //2.Mapping
        //3.Aggregation
        //4.Searching
        //5. Iteration.

    }
}
