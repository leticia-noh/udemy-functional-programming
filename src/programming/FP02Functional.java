package programming;

import java.util.List;
import java.util.stream.Collectors;

public class FP02Functional {

    public static void main(String[] args) {

        List<Integer> numbers = List.of(12, 9, 13, 4, 6, 2, 4, 12, 15);

        int sum = addListFunctional(numbers);
        System.out.println(sum);

        List<Integer> squaredNumbers = squareList(numbers);
        System.out.println();
        System.out.println("Square numbers: " + squaredNumbers);
    }

    private static int sum(int a, int b) {
        System.out.println(a + " + " + b + " = " + (a + b));
        return a + b;
    }

    private static int addListFunctional(List<Integer> numbers) {
        return numbers.stream()
                .reduce(0, FP02Functional::sum);
    }

    private static List<Integer> squareList(List<Integer> numbers) {
        return numbers.stream()
                .map(x -> x * x)
                .collect(Collectors.toList());
    }

}
