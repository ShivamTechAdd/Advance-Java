import java.util.function.BiConsumer;
import java.util.function.BiFunction;

public class realExamples {
    public static void main(String[] args) {
         // <Title> costs $ <Price>.
        BiFunction<String,Double,String> formater = (title,price) ->title + " cost $ "+price;

        System.out.println(formater.apply("Maggie",10.00));
        System.out.println(formater.apply("Parley",5.00));
        System.out.println(formater.apply("Milk",20.00));

        System.out.println();

        BiConsumer<String,Double> formatercon = (title, price) -> System.out.println(title + " cost $ "+price);

        formatercon.accept("Maggie",10.00);
        formatercon.accept("Parley",5.00);
        formatercon.accept("Milk",20.00);
    }
}
