package programming;

import programming.classes.Course;

import java.util.Comparator;
import java.util.List;
import java.util.function.Predicate;
import java.util.stream.Collectors;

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
                createPredicateWithCutoffReviewScore(90);

        final Predicate<Course> reviewScoreGreaterThan95Predicate =
                createPredicateWithCutoffReviewScore(95);

        final Predicate<Course> reviewScoreGreaterThanOrEqualTo95Predicate =
                course -> course.getReviewScore() >= 95;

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

        System.out.println();

        // Comparators
        Comparator<Course> comparingByNumberOfStudentsAsc =
                Comparator.comparing(Course::getNumberOfStudents);

        Comparator<Course> comparingByNumberOfStudentsDesc =
                Comparator.comparing(Course::getNumberOfStudents).reversed();

        Comparator<Course> comparingByNumberOfStudentsAndReviewScoreAsc =
                Comparator.comparingInt(Course::getNumberOfStudents)
                        .thenComparingInt(Course::getReviewScore);

        Comparator<Course> comparingByNumberOfStudentsAndReviewScoreDesc =
                Comparator.comparingInt(Course::getNumberOfStudents)
                        .thenComparingInt(Course::getReviewScore)
                        .reversed();

        // SORTING
        System.out.println("Sort by number of students ascending:");
        System.out.println(courses.stream()
                .sorted(comparingByNumberOfStudentsAsc)
                .collect(Collectors.toList()));

        System.out.println();

        System.out.println("Sort by number of students descending:");
        System.out.println(courses.stream()
                .sorted(comparingByNumberOfStudentsDesc)
                .collect(Collectors.toList()));

        System.out.println();
        System.out.println("Sort by number of students and review score descending:");
        System.out.println(courses.stream()
                .sorted(comparingByNumberOfStudentsAndReviewScoreDesc)
                .collect(Collectors.toList()));

        System.out.println();


        // LIMIT
        System.out.println("Sort by number of students ascending and limit 5:");
        System.out.println(courses.stream()
                .sorted(comparingByNumberOfStudentsAsc)
                .limit(5)
                .collect(Collectors.toList()));

        System.out.println();

        // SKIP
        System.out.println("Sort by number of students ascending and skip 3:");
        System.out.println(courses.stream()
                .sorted(comparingByNumberOfStudentsAsc)
                .skip(3)
                .collect(Collectors.toList()));

        System.out.println();

        // TAKE WHILE
        System.out.println("Print while review score is greater than or equal to 95:");
        System.out.println(courses.stream()
                .takeWhile(reviewScoreGreaterThanOrEqualTo95Predicate)
                .collect(Collectors.toList()));

        System.out.println();

        // MAX
        System.out.println("Max element considering number of students and review score:");
        System.out.println(courses.stream()
                .max(comparingByNumberOfStudentsAndReviewScoreAsc)
                .orElse(null));

        System.out.println();

        System.out.println("Max element considering number of students and review score with review score less than 90:");
        System.out.println(courses.stream()
                .filter(reviewScoreLessThan90Predicate)
                .max(comparingByNumberOfStudentsAndReviewScoreAsc)
                .orElse(null));

        System.out.println();

        // FIND FIRST
        System.out.println("First element with a review score greater than 95:");
        System.out.println(courses.stream()
                .filter(reviewScoreGreaterThan95Predicate)
                .findFirst());

        System.out.println();

        // SUM
        System.out.print("Sum of students from courses with review score greater than 95: ");
        System.out.println(courses.stream()
                .filter(reviewScoreGreaterThan95Predicate)
                .mapToInt(Course::getNumberOfStudents)
                .sum());

        // AVERAGE
        System.out.print("Average of students from courses with review score greater than 95: ");
        System.out.println(courses.stream()
                .filter(reviewScoreGreaterThan95Predicate)
                .mapToInt(Course::getNumberOfStudents)
                .average()
                .orElse(0));

        // COUNT
        System.out.print("Count of courses with review score greater than 95: ");
        System.out.println(courses.stream()
                .filter(reviewScoreGreaterThan95Predicate)
                .count());

        System.out.println();

        // GROUPING BY
        System.out.println("Courses grouped by category:");
        courses.stream()
                .collect(Collectors.groupingBy(Course::getCategory))
                .forEach((category, list) -> System.out.println(category + ": " + list));

        System.out.println();

        System.out.println("Number of courses grouped by category:");
        courses.stream()
                .collect(Collectors.groupingBy(Course::getCategory, Collectors.counting()))
                .forEach((category, number) -> System.out.println(category + ": " + number));

        System.out.println();

        System.out.println("Best reviewed courses by category:");
        courses.stream()
                .collect(Collectors.groupingBy(Course::getCategory, Collectors.maxBy(Comparator.comparing(Course::getReviewScore))))
                .forEach((category, number) -> System.out.println(category + ": " + number.orElse(null)));

        System.out.println();

        System.out.println("Course names by category:");
        courses.stream()
                .collect(Collectors.groupingBy(Course::getCategory,
                        Collectors.mapping(Course::getName, Collectors.toList())))
                .forEach((category, list) -> System.out.println(category + ": " + list));
    }

    private static Predicate<Course> createPredicateWithCutoffReviewScore(int cutoffReviewScore) {
        return course -> course.getReviewScore() > cutoffReviewScore;
    }
}
