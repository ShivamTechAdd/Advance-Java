package org.example;


import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;

public class MethodReferences {
    public static void main(String[] args) {
        //::
        List<String> names = Arrays.asList("Adarsh","Ankit","Shivam");

        //01:Using for Loop
        for(int i=0;i<names.size();i++){
            System.out.println(names.get(i));
        }

        //02:Using for Each loop
        for(String name:names){
            System.out.println(name);
        }

        //03:Advanced for each
        names.forEach(new Consumer<String>() {
            @Override
            public void accept(String s) {
                System.out.println(s);
            }
        });

        //04:using lambda
        names.forEach((name)-> System.out.println(name));

        //05:Using method references.
        names.forEach(System.out::println);

    }
}
