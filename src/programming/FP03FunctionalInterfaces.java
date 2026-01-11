package programming;

import java.util.List;
import java.util.concurrent.ThreadLocalRandom;
import java.util.function.*;

public class FP03FunctionalInterfaces {

    public static void main(String[] args) {

        List<Integer> numbers = List.of(12, 9, 13, 4, 6, 2, 4, 12, 15);

        // PREDICATE
        Predicate<Integer> isEvenPredicate = x -> x%2==0;

        Predicate<Integer> isEvenPredicate2 = new Predicate<Integer>() {
            @Override
            public boolean test(Integer x) {
                return x % 2 == 0;
            }

        };

        // FUNCTION
        Function<Integer, Integer> squareFunction = x -> x * x;

        Function<Integer, Integer> squareFunction2 = new Function<Integer, Integer>() {
            @Override
            public Integer apply(Integer x) {
                return x * x;
            }

        };

        // CONSUMER
        Consumer<Integer> sysoutConsumer = System.out::println;

        Consumer<Integer> sysoutConsumer2 = new Consumer<Integer>() {
            public void accept(Integer x) {
                System.out.println(x);
            }
        };

        numbers.stream()
                .filter(isEvenPredicate2)
                .map(squareFunction2)
                .forEach(sysoutConsumer2);

        // SUPPLIER
        Supplier<Integer> randomIntegerSupplier = () -> ThreadLocalRandom.current().nextInt();
        System.out.println();
        System.out.println(randomIntegerSupplier.get());

        // UNARY OPERATOR
        UnaryOperator<Integer> unaryOperator = x -> 2 * x;
        System.out.println();
        System.out.println(unaryOperator.apply(10));

        // BI PREDICATE
        BiPredicate<Integer, String> biPredicate = (number, str) -> number < 10 && str.length() > 5;
        System.out.println();
        System.out.println(biPredicate.test(2, "in28minutes"));

        // BI FUNCTION
        BiFunction<Integer, String, String> biFunction = (number, str) -> number + " " + str;
        System.out.println();
        System.out.println(biFunction.apply(10, "in28minutes"));

        // BI CONSUMER
        BiConsumer<Integer, String> biConsumer = (number, str) -> {
            System.out.println(number);
            System.out.println(str);
        };
        System.out.println();
        biConsumer.accept(10, "in28minutes");
    }
}
