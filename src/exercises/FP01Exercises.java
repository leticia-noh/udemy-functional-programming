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
* */

import java.util.List;

public class FP01Exercises {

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
}