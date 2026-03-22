package org.example.inbuild;


import java.util.function.BiConsumer;

public class biConsumer {
    public static void main(String[] args) {
        BiConsumer<Integer,Integer> addConsumer = (a,b) -> System.out.println(a+b);
        addConsumer.accept(10,12);
    }
}
