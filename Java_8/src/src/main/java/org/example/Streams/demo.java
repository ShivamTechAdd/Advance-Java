package org.example.Streams;

import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;
import java.util.stream.Stream;

public class demo {
    public static void main(String[] args) {
        //Streams -> Assembly Line / Pipeline.

        List<String> items = Arrays.asList("Milk","Butter","Ghee","Curd");

        for(String item:items) System.out.println(item);
        System.out.println();

        items.forEach((item)-> System.out.println(item));

        System.out.println();

        items.forEach(System.out::println);

        System.out.println();

        Consumer<String> item = (product) -> System.out.println(product);
        items.forEach(item);

        System.out.println();

        //Using Streams;
        Stream<String> stream = items.stream();
        stream.forEach((a) -> System.out.println(a));

        System.out.println();

//        stream.forEach(System.out::println);

        Stream<String> stream1 = items.stream();
        Stream<String> filterStream = stream1.filter((name) -> name.startsWith("B"));
        filterStream.forEach(System.out::println);

        System.out.println();
        //chaining.
        items.stream().filter((name) -> name.startsWith("B")).forEach(System.out::println);

    }
}
