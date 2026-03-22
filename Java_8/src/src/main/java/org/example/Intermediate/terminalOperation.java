package org.example.Intermediate;

import java.util.*;
import java.util.Arrays;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class terminalOperation {
    public static void main(String[] args) {
        // reduce()
        List<Integer>numbers= Arrays.asList(1,3,4,5,6,7,8,10,12,33,46);
        Stream<Integer> integerStream = numbers.stream();

        int sum=integerStream.reduce(0,(acc,num)->acc+num); //accumulator;
        System.out.println(sum);

        int total=numbers.stream().reduce(0,(acc,num)->acc+sum);
        System.out.println(total);

        System.out.println();

        //collect()
        List<Integer> evenNumber=numbers.stream()
                .filter(n -> n % 2 == 0)
                .collect(Collectors.toList());

        System.out.println("Even no:- "+ evenNumber);

        System.out.println();

        Set<Integer> oddNumber=numbers.stream()
                .filter(n -> n % 2 != 0)
                .collect(Collectors.toSet());

        System.out.println("Even no:- "+ oddNumber);

        System.out.println();

        //find & match
        System.out.println(numbers.stream().findFirst().get());
        System.out.println(numbers.stream().findAny().get());

        boolean hasValue = numbers.stream().anyMatch(n ->n == 46);
        System.out.println(hasValue);

        System.out.println();

        // iteration.
        numbers.stream()
                .forEach(n -> System.out.println(n));
    }
}
