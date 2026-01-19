package programming.classes;

import java.util.ArrayList;
import java.util.List;

public class FP09OtherOperations {

    public static void main(String[] args) {

        // Immutable list
        List<String> courses = List.of("Spring", "Spring Boot", "API" , "Microservices", "AWS", "PCF", "Azure", "Docker", "Kubernetes");

        List<String> modifyableCourses = new ArrayList<>(courses);

        // REPLACE ALL
        modifyableCourses.replaceAll(str -> str.toUpperCase());
        System.out.println(modifyableCourses);

        System.out.println();

        // REMOVE IF
        modifyableCourses.removeIf(str -> str.length() < 6);
        System.out.println(modifyableCourses);

    }
}
