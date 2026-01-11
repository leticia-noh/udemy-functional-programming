package exercises;

/*
*  EXERCISES
*
*  1. Print only odd numbers from List.of(12, 9, 13, 4, 6, 2, 4, 12, 15)
*
*  2. Print all courses individually
*   List<String> courses = List.of("Spring", "Spring Boot", "API" , "Microservices", "AWS", "PCF", "Azure", "Docker", "Kubernetes")
*
*  3. Print courses containing the word "Spring"
*
*  4. Print courses whose name have at least 4 letters
*
*  5. Print the cubes of odd numbers
*
*  6. Print the number of characters in each course name
*
*  7. Square every number in a list and find the sum of squares
*
*  8. Cube every number in a list and find the sum of cubes
*
*  9. Find sum of odd numbers in a list
*
*  10. Create a list with even numbers filtered from the numbers List
*
*  11. Create a list with the lengths of all course titles
*
*  12. Find Functional Interface behind the second argument of reduce method. Create an implementation for the Functional Interface.
*      int sum = numbers.stream().reduce(0, Integer::sum);
*
*  13. Do Behavior Parameterization for the mapping logic.
       List squaredNumbers = numbers.stream().map(x -> x * x).collect(Collectors.toList());
*
* */

import java.util.List;
import java.util.function.BinaryOperator;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Exercises {

    public static void main(String[] args) {
        List<Integer> numbers = List.of(12, 9, 13, 4, 6, 2, 4, 12, 15);
        List<String> courses = List.of("Spring", "Spring Boot", "API" , "Microservices", "AWS", "PCF", "Azure", "Docker", "Kubernetes");

        System.out.println("EXERCISE 1");
        printOddNumbersInListFunctional(numbers);
        System.out.println();

        System.out.println("EXERCISE 2");
        printAllCoursesFunctional(courses);
        System.out.println();

        System.out.println("EXERCISE 3");
        printSpringCoursesFunctional(courses);
        System.out.println();

        System.out.println("EXERCISE 4");
        printCoursesWithAtLeastFourLettersFunctional(courses);
        System.out.println();

        System.out.println("EXERCISE 5");
        printCubesOfOddNumbersFunctional(numbers);
        System.out.println();

        System.out.println("EXERCISE 6");
        printNumberOfCharactersFunctional(courses);
        System.out.println();

        System.out.println("EXERCISE 7");
        System.out.println(squareAndAddNumbersInListFunctional(numbers));
        System.out.println();

        System.out.println("EXERCISE 8");
        System.out.println(cubeAndAddNumbersInListFunctional(numbers));
        System.out.println();

        System.out.println("EXERCISE 9");
        System.out.println(addOddNumbersInListFunctional(numbers));
        System.out.println();

        System.out.println("EXERCISE 10");
        System.out.println(createListWithEvenNumbers(numbers));
        System.out.println();

        System.out.println("EXERCISE 11");
        System.out.println(createListWithLengths(courses));
        System.out.println();

        BinaryOperator<Integer> integerSum = new BinaryOperator<Integer>() {
            @Override
            public Integer apply(Integer x, Integer y) {
                return x + y;
            }
        };

        int sum = numbers.stream().reduce(0, integerSum);

        System.out.println("EXERCISE 12");
        System.out.println(sum);
        System.out.println();

        System.out.println("EXERCISE 13");
        List<Integer> squaredNumbers = createListWithCalculatedNumbers(numbers, x -> x * x);
        System.out.println(squaredNumbers);
        List<Integer> cubedNumbers = createListWithCalculatedNumbers(numbers, x -> x * x * x);
        System.out.println(cubedNumbers);
        List<Integer> doubledNumbers = createListWithCalculatedNumbers(numbers, x -> 2 * x);
        System.out.println(doubledNumbers);

    }

    private static void printOddNumbersInListFunctional(List<Integer> numbers) {
        numbers.stream()
                .filter(number -> number % 2 != 0)
                .forEach(System.out::println);
    }

    private static void printAllCoursesFunctional(List<String> courses) {
        courses.stream()
                .forEach(System.out::println);
    }

    private static void printSpringCoursesFunctional(List<String> courses) {
        courses.stream()
                .filter(course -> course.contains("Spring"))
                .forEach(System.out::println);
    }

    private static void printCoursesWithAtLeastFourLettersFunctional(List<String> courses) {
        courses.stream()
                .filter(course -> course.length() >= 4)
                .forEach(System.out::println);
    }

    private static void printCubesOfOddNumbersFunctional(List<Integer> numbers) {
        numbers.stream()
                .filter(number -> number % 2 != 0)
                .map(number -> number * number * number)
                .forEach(System.out::println);
    }

    private static void printNumberOfCharactersFunctional(List<String> courses) {
        courses.stream()
                .map(course -> course.length())
                .forEach(e -> System.out.println(e + " characters"));
    }

    private static int squareAndAddNumbersInListFunctional(List<Integer> numbers) {
        return numbers.stream()
                .map(x -> x * x)
                .reduce(0, Integer::sum);
    }

    private static int cubeAndAddNumbersInListFunctional(List<Integer> numbers) {
        return numbers.stream()
                .map(x -> x * x * x)
                .reduce(0, Integer::sum);
    }

    private static int addOddNumbersInListFunctional(List<Integer> numbers) {
        return numbers.stream()
                .filter(x -> x % 2 != 0)
                .reduce(0, Integer::sum);
    }

    private static List<Integer> createListWithEvenNumbers(List<Integer> numbers) {
        return numbers.stream()
                .filter(x -> x % 2 == 0)
                .collect(Collectors.toList());
    }

    private static List<Integer> createListWithLengths(List<String> courses) {
        return courses.stream()
                .map(String::length)
                .collect(Collectors.toList());
    }

    private static List<Integer> createListWithCalculatedNumbers(List<Integer> numbers, Function<Integer, Integer> function) {
        return numbers.stream()
                .map(function)
                .collect(Collectors.toList());
    }
}