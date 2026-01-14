package programming;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class FP06JoiningStringsAndFlatMap {

    public static void main(String[] args) {

        List<String> courses = List.of("Spring", "Spring Boot", "API" , "Microservices", "AWS", "PCF", "Azure", "Docker", "Kubernetes");

        String commaSeparatedCourses = courses.stream()
                .collect(Collectors.joining(", "));

        System.out.println(commaSeparatedCourses);

        // FLAT MAP
        List<String> list = courses.stream()
                .map(course -> course.split(""))
                .flatMap(Arrays::stream)
                .collect(Collectors.toList());

        System.out.println(list);

        System.out.println();

        // CREATING TUPLES OF COURSES WITH THE SAME NUMBER OF CHARACTERS
        List<String> courses2 = courses;
        List<List<String>> courses3 = courses.stream()
                .flatMap(course -> courses2.stream().filter(course2 -> course.length() == course2.length()).map(course2 -> List.of(course, course2)))
                .filter(courseList -> !courseList.get(0).equals(courseList.get(1)))
                .collect(Collectors.toList());
        System.out.println(courses3);
    }


}
