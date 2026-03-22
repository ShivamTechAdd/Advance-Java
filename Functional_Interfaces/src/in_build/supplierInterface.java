package in_build;
import java.util.function.Supplier;

public class supplierInterface {

        public static void main(String[] args) {
            Supplier<Double> randomNum = () -> Math.random();
            System.out.println(randomNum.get());
    }

}
