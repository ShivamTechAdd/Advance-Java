import java.util.*;
import java.util.ArrayList;
import java.util.function.Consumer;

public class MethodRefrences {
    public static void main(String[] args) {
        //  ::
        List<String> name = Arrays.asList("Alice","Charlie","Bob");
        // 1. using for loop
        for(int i=0;i<name.size();i++){
            System.out.println(name.get(i));
        }

        System.out.println();

        // 2.using for each loop
        for(String names:name){
            System.out.println(names);
        }

        System.out.println();

        // 3.using inhanced for each loop
        name.forEach(new Consumer<String>() {
            @Override
            public void accept(String s) {
                System.out.println(s);
            }
        });

        System.out.println();

        //3 . 3.using enhanced for each loop using lambda exp
        name.forEach((String s) ->{
            System.out.println(s);
        });

        System.out.println();

        // 4.infoult String as data type is understood;
        name.forEach((names) -> System.out.println(names));

        System.out.println();

        //5. method references;
        name.forEach(System.out::println);

    }
}









