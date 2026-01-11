package programming;

import programming.classes.Course;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

public class FP04CustomClass {

    public static void main(String[] args) {

        List<Course> courses = List.of(
                new Course("Spring", "Framework", 98, 20000),
                new Course("Spring Boot", "Framework", 95, 18000),
                new Course("API", "Microservices", 97, 22000),
                new Course("Microservices", "Microservices", 96, 25000),
                new Course("FullStack", "FullStack", 91, 14000),
                new Course("AWS", "Cloud", 92, 21000),
                new Course("Azure", "Cloud", 99, 21000),
                new Course("Docker", "Cloud", 92, 20000),
                new Course("Kubernetes", "Cloud", 91, 20000)
        );

        // Predicates
        final Predicate<Course> reviewScoreGreaterThan90Predicate =
                course -> course.getReviewScore() > 90;

        final Predicate<Course> reviewScoreGreaterThan95Predicate =
                course -> course.getReviewScore() > 95;

        final Predicate<Course> reviewScoreLessThan90Predicate = course -> course.getReviewScore() < 90;

        // ALL MATCH
        System.out.print("All courses have review score greater than 90: ");
        System.out.println(courses.stream()
                .allMatch(reviewScoreGreaterThan90Predicate));

        System.out.print("All courses have review score greater than 95: ");
        System.out.println(courses.stream()
                .allMatch(reviewScoreGreaterThan95Predicate));

        System.out.println();

        // NONE MATCH
        System.out.print("No course has review score greater than 95: ");
        System.out.println(courses.stream()
                .noneMatch(reviewScoreGreaterThan95Predicate));

        System.out.print("No course has review score less than 90: ");
        System.out.println(courses.stream()
                .noneMatch(reviewScoreLessThan90Predicate));

        System.out.println();

        // ANY MATCH
        System.out.print("At least one course has review score less than 90: ");
        System.out.println(courses.stream()
                .anyMatch(reviewScoreLessThan90Predicate));

        System.out.print("At least one course has review score greater than 95: ");
        System.out.println(courses.stream()
                .anyMatch(reviewScoreGreaterThan95Predicate));

    }
}
