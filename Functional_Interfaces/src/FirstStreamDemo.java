import java.util.*;
import java.util.Arrays;

// Stream Pipeline .

import java.lang.reflect.Array;
import java.util.function.Predicate;
import java.util.stream.Stream;

public class FirstStreamDemo {

    static Predicate<Integer> p = new Predicate<Integer>() {
        @Override
        public boolean test(Integer integer) {
            int rem = integer % 2;
            if(rem==0) return true;
            return false;
        }
    };

    //Trimed version.

    static Predicate<Integer> p2 = (integer) -> integer % 2 == 0;


    public static void main(String[] args) {
        List<Integer> noumber = Arrays.asList(1,2,3,4,5,6,7,8,10,11,12);

        // LIST: EVEN NUMBERS List with streams.
        Stream<Integer> integerStream1=noumber.stream();
        Stream<Integer> integerStream2=integerStream1.filter(p2); // or p
        List<Integer> evenNo = integerStream2.toList();
        System.out.println("Even numbers list with streams 2. "+ evenNo);

        System.out.println();

        //More concise version of above code of stream.
        List<Integer> evenList = noumber.stream() // source
                .filter(p2) //intermediate operation
                .toList(); //final collection.
        System.out.println("Even numbers list with streams 2. "+ evenList);

        System.out.println();

        //without predicate initialization
        //More concise version of above code of stream.
        List<Integer> evenList2 = noumber.stream() // source
                .filter(num -> num % 2 ==0) //intermediate operation
                .toList(); //final or terminal operation.
        System.out.println("Even numbers list with streams . "+ evenList2);

        System.out.println();
        // In one Line
        List<Integer> oddList = noumber.stream().filter(num -> num % 2 !=0).toList();
        System.out.println("Odd numbers list with streams . "+ oddList);


    }
}
