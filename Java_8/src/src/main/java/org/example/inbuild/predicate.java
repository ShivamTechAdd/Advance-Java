package org.example.inbuild;

import java.util.function.BiPredicate;
import java.util.function.Predicate;

public class predicate { //Accepts one arg and returns boolean value
    public static void main(String[] args) {

        Predicate<Integer> isEven = n -> n%2 == 0;
        System.out.println(isEven.test(101));

        BiPredicate<Integer,Integer> isSumEven = (a,b)->(a+b) % 2 == 0;
        System.out.println(isSumEven.test(10,20));
    }
}

