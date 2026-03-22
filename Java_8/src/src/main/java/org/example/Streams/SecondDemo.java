package org.example.Streams;


import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.List;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

// hands on with streams / Pipelines.
public class SecondDemo {

    static Predicate<Integer> p = (n) -> n%2 == 0;

    public static void main(String[] args) throws IOException {

        List<Integer> numbers = Arrays.asList(1,2,3,4,5,6,7,8);

        //List: Even Number from numbers list.
        List<Integer> result = numbers.stream() // source
                .filter((n)->n%2 == 0) //intermediate operation, (p)
                .toList();                  // reduce / terminal.
        System.out.println("Even no list is :- "+result);

        System.out.println();

        List<Integer> ans = numbers.stream()
                .filter(p)
                .collect(Collectors.toList());
        System.out.println("Even no list is :- "+ans);

        System.out.println();

        // use array
        int[]numberArr = {1,2,3,4,5};
        IntStream integerStream = Arrays.stream(numberArr);
        integerStream.forEach(System.out::println);

//        System.out.println();
//        Stream<Stream> streamStream = Stream.of("a","b","c");
//        Stream<Integer> integerStream1 = Stream.iterate(0,n -> n+2);
//        integerStream1.forEach(System.out::println);

        Stream<String> fileStream = Files.lines(Path.of("C:\\Users\\ganes\\Downloads\\2220837_Adarsh.pdf"));

        Stream<String> emptyStream = Stream.empty();


    }
}
