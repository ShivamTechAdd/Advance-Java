package org.example.inbuild;


import java.util.function.BiFunction;

public class Bifunction {

    public static BiFunction<Integer,Integer,Integer> addFunction1 = (a,b) -> a+b;
    public static BiFunction<Integer,Integer,Integer> addFunction2 = Integer::sum;

    public static void main(String[] args) {
        System.out.println(addFunction1.apply(10,20));
        System.out.println(addFunction2.apply(10,20));
    }
}
