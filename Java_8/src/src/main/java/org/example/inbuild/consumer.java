package org.example.inbuild;


import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;

public class consumer {
    public static Consumer<String> consumer1 = (str)-> System.out.println(str);
    public static Consumer<String> consumer2 = System.out::println;

    public static void main(String[] args) {
//        Consumer<String> consumer1 = (str)-> System.out.println(str);
        consumer1.accept("Hello");
        consumer2.accept("Adarsh");

        Consumer consumer3 = str -> System.out.println("Length:- "+str);
        consumer3.accept("Raghav");

        List<Integer> numbers = Arrays.asList(1,2,3,4,5,6);

        Consumer<Integer> mult = n -> System.out.println(2*n);
        numbers.forEach(mult);

//        numbers.forEach((n)-> System.out.println(n*2));


    }
}
