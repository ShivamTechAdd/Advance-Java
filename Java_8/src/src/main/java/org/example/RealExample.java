package org.example;

import java.util.function.BiConsumer;
import java.util.function.BiFunction;

public class RealExample {
    public static void main(String[] args) {
        //< title > costs $<price>;

        BiFunction<String,Integer,String> formater = (title, price) -> title + " cost $ "+price;
        System.out.println(formater.apply("Milk",75));

        BiConsumer<String,Integer> consumer = (title, price)-> System.out.println(title + " cost $ "+price);
        consumer.accept("Milk",75);

    }
}
