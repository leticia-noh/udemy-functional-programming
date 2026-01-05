package programming;

import java.util.Arrays;
import java.util.List;

public class FP01Functional {

    public static void main(String[] args) {

        List<Integer> numbers = List.of(12, 9, 13, 4, 6, 2, 4, 12, 15);

        printAllNumbersInListFunctional(numbers);
        System.out.println();
        printEvenNumbersInListFunctional(numbers);
        System.out.println();
        printSquaresOfEvenNumbersInListFunctional(numbers);
    }

    private static void printAllNumbersInListFunctional(List<Integer> numbers) {

        // What to do?
        numbers.stream()
                .forEach(System.out::println);  // method reference
    }

    private static void printEvenNumbersInListFunctional(List<Integer> numbers) {

        // What to do?
        numbers.stream()
                .filter(number -> number % 2 == 0)  // filter - only allow even numbers
                .forEach(System.out::println);
    }

    private static void printSquaresOfEvenNumbersInListFunctional(List<Integer> numbers) {

        numbers.stream()
                .filter(number -> number % 2 == 0)  // filter - only allow even numbers
                .map(number -> number * number)  // mapping: x -> x * x
                .forEach(System.out::println);
    }
}
