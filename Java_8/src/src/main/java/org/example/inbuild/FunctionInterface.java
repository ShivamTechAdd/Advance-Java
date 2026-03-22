package org.example.inbuild;

import java.util.function.Function;

public class FunctionInterface {

    public static Function<Integer,Integer> addFunction = (a)->a+3;
    public static Function<Integer,String> subFunction = (a)->a+" - "+3;

    public static Function<Integer,String> combinedFunction = addFunction.andThen(subFunction); //Chaning method.

    public static void main(String[] args) {
        System.out.println(addFunction.apply(20));
        System.out.println(subFunction.apply(2));
        System.out.println(combinedFunction.apply(10));
    }
}



