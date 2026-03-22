package org.example.inbuild;

import java.util.function.Supplier;

public class supplier {
    public static void main(String[] args) {
        Supplier<Double> randomNum = () -> Math.random();
        System.out.println(randomNum.get());
    }
}
